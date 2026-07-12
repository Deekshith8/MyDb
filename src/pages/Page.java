package pages;

import java.nio.ByteBuffer;

public class Page {

    private ByteBuffer buffer;

    private PageHeaders pageHeaders;


    public Page(ByteBuffer buffer, PageHeaders pageHeaders) {
        this.buffer = buffer;
        this.pageHeaders = pageHeaders;
    }


    public ByteBuffer getByteBuffer(){
        return this.buffer;
    }

    public PageHeaders getPageHeaders(){
        return this.pageHeaders;
    }

    public static Page convertToPage (ByteBuffer pageBuffer){
          
          int pageId = pageBuffer.getInt(0);
          int freeSpacePointer = pageBuffer.getInt(4);
        //   int rowCount = pageBuffer.getInt(8);
        //   int reserved = pageBuffer.getInt(12);

          PageHeaders pageHeaders = new PageHeaders(freeSpacePointer , pageId );

          return new Page(pageBuffer , pageHeaders);
     }

}
