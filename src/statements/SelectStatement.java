package statements;

public class SelectStatement extends Statement {

    private TableMetadata tableMetadata;

    public SelectStatement(String tableName) {
        super(tableName);
    }


    public void setTableMetadata(TableMetadata metadata){
        this.tableMetadata = metadata;
    }

    public TableMetadata  getTableMetadata(){
        return this.tableMetadata;
    }
 
}
