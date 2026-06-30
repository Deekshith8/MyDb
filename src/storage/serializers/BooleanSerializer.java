package storage.serializers;

import java.nio.ByteBuffer;

public class BooleanSerializer {


     public void serialize(ByteBuffer buffer , String value){
         buffer.put((byte)
                        (Boolean.parseBoolean(value) ? 1 : 0));
     }   
     
     
     public Boolean deserialize(ByteBuffer buffer){
      return buffer.get() == 1 ? Boolean.TRUE : Boolean.FALSE;
    }

}
