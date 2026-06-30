package statements;

public class Column {

    private final String columnName;

    private final DataType dataType;

    public Column(String name, DataType dataType) {
        this.columnName = name;
        this.dataType = dataType;
    }


    public String getColumnName() {
        return columnName;
    }
    public DataType getDataType() {
        return dataType;
    }

    

}
