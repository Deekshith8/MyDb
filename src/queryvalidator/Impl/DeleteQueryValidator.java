package queryvalidator.Impl;

import java.util.List;

import queryvalidator.QueryValidator;
import statements.Column;
import statements.DataType;
import statements.InsertStatement;
import statements.Statement;
import statements.TableMetadata;
import storage.StorageService;
import storage.StorageServiceImpl;

public class DeleteQueryValidator implements  QueryValidator {

    private StorageService storageService;

    public DeleteQueryValidator(){
        this.storageService = new StorageServiceImpl();
    }

    @Override
    public boolean validate(Statement s) {

         if(!storageService.tableExists(s.getTableName())) {
            throw new RuntimeException(
                "Table does not exist");
        }
         
        // get metadata for the table from storage and validate columns and values
        TableMetadata metadata = storageService.getTableMetadata(s.getTableName());

        // check for condition present in DeletStatement  and check if column is present in table 

        


        

        return true;

       
    }

}
