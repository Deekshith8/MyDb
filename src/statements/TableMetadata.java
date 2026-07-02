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

    public Column getColumnByName(String columnName) {
        for (Column column : columns) {
            if (column.getColumnName().equalsIgnoreCase(columnName)) {
                return column;
            }
        }
        return null; // Return null if the column is not found
    }


}
