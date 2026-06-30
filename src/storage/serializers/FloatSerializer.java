package storage.serializers;

import java.nio.ByteBuffer;

public class FloatSerializer {

    public void serialize(ByteBuffer buffer , String value){
        buffer.putFloat(Float.parseFloat(value));
    }


     public Float deserialize(ByteBuffer buffer){
      return  buffer.getFloat();
    }

}
