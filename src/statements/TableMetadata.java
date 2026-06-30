package statements;

public class TableMetadata {

    private String tableName;
    private Column[] columns;

    public TableMetadata(String tableName, Column[] columns) {
        this.tableName = tableName;
        this.columns = columns;
    }

    public String getTableName() {
        return tableName;
    }

    public Column[] getColumns() {
        return columns;
    }


}
