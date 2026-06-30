package executor;

import parser.SqlParserUtil;
import queryvalidator.QueryValidatorFactory;
import statements.Statement;
import storage.StorageService;
import storage.StorageServiceImpl;

public class ExecutorImpl implements Executor {

    QueryValidatorFactory  queryValidatorfactory;

    StorageService storageService;


    public ExecutorImpl() {
        // constructor
        this.queryValidatorfactory = new QueryValidatorFactory();
        this.storageService = new StorageServiceImpl();
    }

    @Override
    public void execute(String query) {

            // parse it or change it to statement class validate it  and exeucte using storage

            Statement s =  SqlParserUtil.parseSql(query.trim());

             // validate query 
            queryValidatorfactory.getQueryValidator(s).validate(s);


            storageService.execute(s);

    }

}