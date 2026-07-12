package fileStorage.model;

import java.nio.ByteBuffer;

public class FileHeader {

    private int noOfPages; // from file 

    private int headerSize;

    public FileHeader(int noOfPages){
        this.noOfPages = noOfPages;
        this.headerSize = 4;
    }

    public int getNoOfPages(){
        return this.noOfPages;
    }

    public int getHeaderSize(){
        return this.headerSize;
    }
    

    public ByteBuffer toByteBuffer(){
        ByteBuffer buffer = ByteBuffer.allocate(headerSize);
        buffer.putInt(0, noOfPages);

        return buffer.flip();
    }
}
