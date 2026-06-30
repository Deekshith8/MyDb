package statements;

public class DeleteStatement extends  Statement{

    private String condition;

    public DeleteStatement(String tableName , String condition){
        super(tableName);
        this.condition = condition;
    } 

    public String getCondition(){
        return this.condition;
    }

}
