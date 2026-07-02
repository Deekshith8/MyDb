package statements;

public class DeleteStatement extends  Statement{

    private String condition;

    private String conditionColName;

    private Object conditionColValue;

    private DataType conditionColDataType;

    private TableMetadata tableMetadata;

    public DeleteStatement(String tableName , String condition) {
        super(tableName);
        this.condition = condition;
    } 


    public String getCondition(){
        return this.condition;
    }

    public void setConditionColName(String conditionColName){
        this.conditionColName = conditionColName;
    }

     public void setConditionColValue(Object conditionColValue){
        this.conditionColValue = conditionColValue;
    }

     public void setConditionColDataType(DataType conditionColDataType){
        this.conditionColDataType = conditionColDataType;
    }
    public String getConditionColName(){
        return this.conditionColName;
    }

    public Object getConditionColValue(){
        return this.conditionColValue;
    }

    public DataType getConditionColDataType(){
        return this.conditionColDataType;
    }

    public void setTableMetadata(TableMetadata metadata){
        this.tableMetadata = metadata;
    }

    public TableMetadata getTableMetadata(){
        return this.tableMetadata;
    }

}
