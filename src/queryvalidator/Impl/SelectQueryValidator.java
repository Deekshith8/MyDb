package queryvalidator.Impl;

import queryvalidator.QueryValidator;
import statements.SelectStatement;
import statements.Statement;
import statements.TableMetadata;
import storage.StorageService;
import storage.StorageServiceImpl;

public class SelectQueryValidator implements QueryValidator {

    private StorageService storageService;

    public SelectQueryValidator(){
        this.storageService = new StorageServiceImpl();
    }

    @Override
    public boolean validate(Statement s) {

        SelectStatement ss = (SelectStatement) s;

        // for now this internally throws no such file exception
        TableMetadata metadata = storageService.getTableMetadata(ss.getTableName());
        
        ss.setTableMetadata(metadata);
        return true;
    }

}
