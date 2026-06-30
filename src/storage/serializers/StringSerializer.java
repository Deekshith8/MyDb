package storage.serializers;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public class StringSerializer {



    public void serialize(ByteBuffer buffer , String value){
      byte[] bytes = value.getBytes(StandardCharsets.UTF_8);

       buffer.putInt(bytes.length);

        buffer.put(bytes);

    }      
    
    public String deserialize(ByteBuffer buffer){

      int len =  buffer.getInt();

       byte[] bytes = new byte[len];

       buffer.get(bytes);


       return new String(bytes, StandardCharsets.UTF_8);

    }

}
