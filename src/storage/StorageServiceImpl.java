package storage;

import fileStorage.FileManager;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import statements.Column;
import statements.CreateTableStatement;
import statements.DataType;
import statements.DeleteStatement;
import statements.DeleteTableStatement;
import statements.InsertStatement;
import statements.SelectStatement;
import statements.Statement;
import statements.TableMetadata;
import storage.serializers.RowSerializer;

public class StorageServiceImpl implements StorageService {

    private static final String DATA_FILE_PREFIX = "_data";
    private static final String METADATA_FILE_PREFIX = "_metadata";

    private static final String SEPARATOR = " ,";
    private static final String NEW_LINE_STRING = "\n";
    
    private FileManager fileManager;

    private RowSerializer rowSerializer;

    public StorageServiceImpl() {
        fileManager = new FileManager();
        this.rowSerializer = new RowSerializer();
    }



    @Override
    public void execute(Statement s) {
        if (s instanceof CreateTableStatement) {
            createTable((CreateTableStatement) s);
        } else if (s instanceof InsertStatement) {
            insert((InsertStatement) s);
        } else if (s instanceof DeleteTableStatement) {
            deleteTable((DeleteTableStatement) s);
        } else if (s instanceof SelectStatement) {
             selectTable((SelectStatement)s);
        } else if (s instanceof DeleteStatement){
              delete((DeleteStatement) s);
        } else {
            throw new UnsupportedOperationException("Unsupported statement type: " + s.getClass().getName());
        }
    }


    
     @Override
    public boolean tableExists(String tableName) {
        return fileManager.dirExists(tableName);
    }


    
     @Override
    public TableMetadata getTableMetadata(String tableName) {
        
        List<String> allLines = fileManager.readFile(tableName, tableName + METADATA_FILE_PREFIX);

         Column[] columns =  new Column[allLines.size()];

         int x = 0;

        for(String s : allLines){

            String[] cols = s.split(SEPARATOR);

            String colName = cols[0].trim();

            DataType dataType = DataType.fromString(cols[1].trim());

            Column c = new Column(colName, dataType);

            columns[x] = c;
            x++;
        }

         
        return new TableMetadata(tableName, columns) ; // Replace with actual implementation
    }



    

   /**
    *  proxy method to create table directory, data file and metadata file for the table
    * if any of the steps fail, we need to rollback the previous steps to maintain atomicity
    */

    
    private void createTable(CreateTableStatement createTableStatement) {
       
        String tableName = createTableStatement.getTableName();

        try{
           fileManager.createdir( tableName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create table: " + tableName, e);
        }

        try {
            fileManager.createFile( tableName , tableName+ DATA_FILE_PREFIX);
        } catch (Exception e) {

            // rollback for created directory 
            throw new RuntimeException("Failed to create data file for table: " + tableName, e);
        }

        try{
            createMetaDataFile(createTableStatement);
        } catch (Exception e) {
            // rollback for created directory and data file
            throw new RuntimeException("Failed to create metadata file for table: " + tableName, e);
        }
       

        // successfully created table dir , table_data and metadata file
    }

    
    private void insert(InsertStatement insertStatement ) {
       
      // write to file tablename , data file , StringBuilder ;
      // for now we store everything as string ,in v1 we will change it to byet form 
        
      ByteBuffer buffer = rowSerializer.serialize(insertStatement, insertStatement.getTableMetadata());
      
      
      String tableName  = insertStatement.getTableName();

      String dataFile = insertStatement.getTableName() + DATA_FILE_PREFIX;
      fileManager.createIfNotExistAndWriteContent(tableName , dataFile, buffer);

    }

    
    private void deleteTable(DeleteTableStatement deleteStatement) {
        String tableName = deleteStatement.getTableName();

        try {
            fileManager.deleteDir(tableName);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("Error while deleting table "+ tableName);
        }
    }

    private void createMetaDataFile(CreateTableStatement createTableStatement) {
        // Implement the logic to create a metadata file for the table
        // This could involve writing the table schema to a file in the table's directory

        String tableName = createTableStatement.getTableName();

        StringBuilder metadataContent = new StringBuilder();

        for(Column column : createTableStatement.getColumns()) {
            metadataContent.append(column.getColumnName())
                           .append(SEPARATOR)
                           .append(column.getDataType())
                           .append(NEW_LINE_STRING);
        }
        
        fileManager.createIfNotExistAndWriteContent( tableName, tableName + METADATA_FILE_PREFIX, metadataContent.toString());
    }


    private String selectTable(SelectStatement s){

       long start = System.currentTimeMillis();

        ByteBuffer buffer = fileManager.readFileInBuffer( s.getTableName() , s.getTableName() + DATA_FILE_PREFIX);


        while(buffer.hasRemaining()){
          
            Map<String , Object[]> map = rowSerializer.deserializeRow(buffer, s.getTableMetadata());

           for (Map.Entry<String, Object[]> entry : map.entrySet()) {
                Object val = entry.getValue()[0];
                System.out.print(entry.getKey() + " " + val + " ");
            }
            System.out.println();


        }

      
        long end = System.currentTimeMillis();

        System.out.println("time taken to read every row in file :" + (end - start));

        return null;
    }



    private void delete(DeleteStatement s){

       // read from file channel to buffer whole file 

        ByteBuffer buffer = fileManager.readFileInBuffer( s.getTableName() , s.getTableName() + DATA_FILE_PREFIX);
   
         
        String str = s.getConditionColName();

        Object value = s.getConditionColValue();

        
        boolean found = false;

         while(buffer.hasRemaining()){

            int rowStart = buffer.position();

          
            Map<String , Object[]> map = rowSerializer.deserializeRow(buffer, s.getTableMetadata());

            int rowEnd  = buffer.position();

            for(Map.Entry<String, Object[]> entry : map.entrySet()){

                System.out.print(entry.getKey() + " " + entry.getValue()[0].toString() + " ");

                String col = (String) entry.getKey();

                Object val = entry.getValue()[0];

                DataType type = (DataType) entry.getValue()[1];

                if(str.equalsIgnoreCase(col) && isSame(val, type , value)){
                    // remove the row and move 
                     int rowlen = rowEnd - rowStart;
                     removeBytes(buffer, rowStart, rowlen);
                      found = true;
                     break;

                }


            }


            System.out.println();


        }


        if(found){
            // write the buffer back to file 
            fileManager.createIfNotExistAndWriteContent(s.getTableName(), s.getTableName() + DATA_FILE_PREFIX, buffer);
        }
       

    }

    private boolean isSame(Object val , DataType type , Object value){
        
        switch(type){
            case INT:
                Integer i = (Integer)val;
                Integer j = (Integer) value;
                return i.equals(j);

            case FLOAT:
                Float f1 = (Float) val;
                Float  f2= (Float) value;
                return f1.equals(f2);
            
            case BOOLEAN:
                Boolean b1 = (Boolean) val;
                Boolean b2 = (Boolean)value;
                return b1.equals(b2);

            case STRING:   
                String s1 = (String) val;
                String s2 = (String) value;
                return s1.equalsIgnoreCase(s2);
                
            default:
                throw new RuntimeException("Invalid Datatype :" + type.name());    


        }
    }


    public void removeBytes(ByteBuffer buffer, int start, int length) {

        byte[] data = buffer.array();

        int currentSize = buffer.limit();

        // Shift remaining bytes to the left
        System.arraycopy(
                data,
                start + length,          // Source
                data,
                start,                   // Destination
                currentSize - (start + length)
        );

        // Reduce logical size of buffer
        buffer.limit(currentSize - length);

        // Reset for writing back to file
        buffer.position(0);
    }

  
}
