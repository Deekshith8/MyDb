package queryvalidator.Impl;

import queryvalidator.QueryValidator;
import statements.Statement;
import storage.StorageService;
import storage.StorageServiceImpl;

public class DeleteTableQueryValidator implements QueryValidator {

     private StorageService storageService;

     public DeleteTableQueryValidator(){
        this.storageService = new StorageServiceImpl();
     }


    @Override
    public boolean validate(Statement s) {
        // check if table is there 
        String tableName = s.getTableName();
        if(!storageService.tableExists(tableName)){
            throw new RuntimeException("Table " + tableName + " doesnt exist");
        }
        
        return true;
    }

}
