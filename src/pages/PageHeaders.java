package pages;

public class PageHeaders {

    private int pageId;

    private int freeSpacePointer ;

    // private int rowCount ;

    // private int reserved;
    

    // public PageHeaders(int freeSpacePointer , int pageId , int rowcount , int reserved){
    //     this.freeSpacePointer = freeSpacePointer;
    //     this.pageId  = pageId;
    //     this.rowCount = rowcount;
    //     this.reserved = 0;
    // }


    /* for now we will not add/get row count and reserved 
     */
    public PageHeaders(int freeSpacePointer , int pageId){
        this.freeSpacePointer = freeSpacePointer;
        this.pageId  = pageId;
    }

    public int getFreeSpacePointer(){
        return this.freeSpacePointer;
    }

    public int getPageId(){
        return this.pageId;
    }

    // public int getRowCount(){
    //    return this.rowCount;
    // }

    // public int getReserved(){
    //     return this.reserved;
    // }
}
