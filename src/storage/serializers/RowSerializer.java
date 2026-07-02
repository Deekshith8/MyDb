package storage.serializers;

import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import statements.Column;
import statements.DataType;
import statements.InsertStatement;
import statements.TableMetadata;

public class RowSerializer {

    private BooleanSerializer booleanSerializer;

    private Intserializer intserializer;

    private StringSerializer stringSerializer;

    private FloatSerializer floatSerializer;

     public RowSerializer(){
         this.booleanSerializer = new BooleanSerializer();
         this.floatSerializer= new FloatSerializer();
         this.intserializer = new Intserializer();
         this.stringSerializer = new StringSerializer();
     }

      public ByteBuffer serialize( InsertStatement statement,
                                      TableMetadata metadata) {

             ByteBuffer buffer = ByteBuffer.allocate(4096);

             Column[] columns = metadata.getColumns();

            List<String> values = statement.getValues();

             for (int i = 0; i < values.size(); i++) {

                String value = values.get(i);

                DataType type = columns[i].getDataType();

                 putInBuffer(buffer, type, value);
       
            }

         buffer.flip();

         return buffer;
    }



    private void putInBuffer(ByteBuffer buffer , DataType type , String value){
         switch (type) {

            case INT ->
                intserializer.serialize(buffer , value);

            case FLOAT ->
                floatSerializer.serialize(buffer , value);

            case BOOLEAN ->
                 booleanSerializer.serialize(buffer , value);

            case STRING -> {

                  stringSerializer.serialize(buffer , value);
            }
        }
    }




    
    public Map<String , Object[]> deserializeRow(ByteBuffer buffer , TableMetadata metadata){
        
        Map<String , Object[]> map = new LinkedHashMap<>();


          Column[] columns =   metadata.getColumns();

          for(Column c : columns){
              Object val = deserializeFromBuffer(buffer, c.getDataType());
               map.put(c.getColumnName() , new Object[]{val , c.getDataType()});
          }

            return map;

    }


    private Object deserializeFromBuffer(ByteBuffer buffer , DataType type){
         
        Object val = null;
         switch (type) {

            case INT ->
               val = intserializer.deserialize(buffer );
            

            case FLOAT ->
               val = floatSerializer.deserialize(buffer );

            case BOOLEAN ->
                val = booleanSerializer.deserialize(buffer);

            case STRING ->
                val = stringSerializer.deserialize(buffer );
    
        }

        return val;
    }



}
