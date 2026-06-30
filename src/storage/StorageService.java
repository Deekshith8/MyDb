package storage;

import statements.Statement;
import statements.TableMetadata;

public interface StorageService {

    // public void createTable(Statement createTableStatement);

    // public void insert(InsertStatement insertStatement);

    // public void delete(DeleteStatement deleteStatement);

    // //public void select(SelectStatement selectStatement);


    public boolean tableExists(String tableName);


    public void execute(Statement s);


    public TableMetadata getTableMetadata(String tableName);

}
