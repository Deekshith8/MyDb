package pages;

import fileStorage.FileManager;
import fileStorage.PathsUtil;
import fileStorage.model.FileHeader;
import java.nio.ByteBuffer;

public class PageManager {


     private final static int PAGE_SIZE = 4096;

     private final static int MIN_PAGE_FREE_SPACE = PAGE_SIZE / 8;

     private FileManager fileManager ;
     

     public PageManager(){
       this.fileManager = new FileManager();
     }



     public Page getWritablePage(String tableName , int requiredSpace){
           
          FileHeader fileHeader = fileManager.getDataFileHeaders(PathsUtil.getDataFilePath(tableName));

           int lastPagePointer  = (fileHeader.getNoOfPages() - 1) * PAGE_SIZE + fileHeader.getHeaderSize() ; 


            ByteBuffer pageBuffer = fileManager.readFileFromOffsetTo(PathsUtil.getDataFilePath(tableName), lastPagePointer, PAGE_SIZE); 


            Page page = Page.convertToPage(pageBuffer);

            if(page.getPageHeaders().getFreeSpacePointer() + requiredSpace >= PAGE_SIZE - MIN_PAGE_FREE_SPACE ){
                page  = createNewPage(tableName);
            }

          return page;
     }


     public Page createNewPage(String tableName){

       FileHeader fileHeader = fileManager.getDataFileHeaders(PathsUtil.getDataFilePath(tableName));

        long offset = fileHeader.getNoOfPages() * PAGE_SIZE + fileHeader.getHeaderSize();
        
        ByteBuffer pageBuffer = ByteBuffer.allocate(PAGE_SIZE);

        pageBuffer.putInt(0, fileHeader.getNoOfPages()+1); // set pageId
        pageBuffer.putInt(4, 8); // set freeSpacePointer to 8 (after the page header)
        return createPageFromOffset(tableName , offset , pageBuffer );
     }


     private Page createPageFromOffset(String tableName, long offset , ByteBuffer pageBuffer){
        
        String path = PathsUtil.getDataFilePath(tableName);
       
        pageBuffer = fileManager.writeFileFromOffset(path, offset, pageBuffer);

       return Page.convertToPage(pageBuffer);
     }


    


    

}
