package statements;

public abstract class Statement {

     private final String tableName;  

    public Statement(String tableName) {
        this.tableName = tableName;
    }


    public String getTableName() {
        return tableName;
    }
}
