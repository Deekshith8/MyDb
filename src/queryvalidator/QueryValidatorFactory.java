package queryvalidator;

import queryvalidator.Impl.CreateQueryValidator;
import queryvalidator.Impl.DeleteQueryValidator;
import queryvalidator.Impl.DeleteTableQueryValidator;
import queryvalidator.Impl.InsertQueryValidator;
import queryvalidator.Impl.SelectQueryValidator;
import statements.CreateTableStatement;
import statements.DeleteStatement;
import statements.DeleteTableStatement;
import statements.InsertStatement;
import statements.SelectStatement;
import statements.Statement;

public class QueryValidatorFactory {

        public static QueryValidator getQueryValidator(Statement s) {
            if (s instanceof CreateTableStatement) {
                return new CreateQueryValidator();
            } else if (s instanceof InsertStatement) {
                return new InsertQueryValidator();
            } else if (s instanceof DeleteTableStatement) {
                return new DeleteTableQueryValidator();
            } else if (s instanceof SelectStatement) {
                return new SelectQueryValidator();
            } else if (s instanceof DeleteStatement){
               return new DeleteQueryValidator();
            } else {
                throw new IllegalArgumentException("Unsupported statement type: " + s.getClass().getName());
            }
        }

}
