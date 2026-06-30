package queryvalidator.Impl;

import java.util.List;
import queryvalidator.QueryValidator;
import statements.Column;
import statements.DataType;
import statements.InsertStatement;
import statements.Statement;
import statements.TableMetadata;
import storage.StorageService;
import storage.StorageServiceImpl;

public class InsertQueryValidator implements QueryValidator {

    // need to implement singleton pattern for storage service to avoid multiple instances 
    // and also to maintain consistency across the application

    private StorageService storageService;

    public InsertQueryValidator() {
         storageService = new StorageServiceImpl();
    }



    /**
     * validate insert query
     * 
     * 1. check if table exists
     * 2. check if columns exist
     * 3. check if values are of correct type
     */
    @Override
    public boolean validate(Statement s) {

        // validate if table exists

        if(!storageService.tableExists(s.getTableName())) {
            throw new RuntimeException(
                "Table does not exist");
        }
         
        // get metadata for the table from storage and validate columns and values
        TableMetadata metadata = storageService.getTableMetadata(s.getTableName());


        // ... validation logic here ...

        InsertStatement ins = (InsertStatement) s;
        ins.setTableMetaData(metadata);

        List<String> values = ins.getValues();


        Column[] columns = metadata.getColumns();

        for(int i = 0 ; i < values.size() ; i++){

            // not handled OOM expection, as we are assuming values size and columns in metadata are equal 

            DataType dataType = columns[i].getDataType();

            parseValue(values.get(i) , dataType );

        }


        

        return true;
    }


    private void parseValue(String value , DataType dataType ){
          
        switch (dataType) {
            case INT:
                try {
                    Integer i = Integer.parseInt(value); 
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Invalid value for type: "+ dataType.toString());
                }
                break;
            case FLOAT:
                try {
                    Float f = Float.parseFloat(value); 
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Invalid value for type: "+ dataType.toString());
                }
                break;
                
            case BOOLEAN:
             
                 if(!value.equalsIgnoreCase("true") &&  !value.equalsIgnoreCase("false")) 
                      throw new RuntimeException("Invalid value for type: "+ dataType.toString());
                break;

             case STRING:
                // no need to check starting and ending chars of ' '
                break;        
            default:
                throw new RuntimeException("value " + value + " if of Unrecognised datatype.");
        }
    }

}
