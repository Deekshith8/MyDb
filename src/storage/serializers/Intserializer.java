package storage.serializers;

import java.nio.ByteBuffer;

public class Intserializer {

    public void serialize(ByteBuffer buffer , String value){
         buffer.putInt(Integer.parseInt(value));
    }

    public Integer deserialize(ByteBuffer buffer){
      return  buffer.getInt();
    }
   

}
