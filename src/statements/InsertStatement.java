package statements;

import java.util.List;

public class InsertStatement extends Statement {

    /**
     * for now we allow insert with all values 
     * so that we can validate with our data sequentially for all values 
     */
    private final List<String> values;

    private TableMetadata tableMetadata;

    public InsertStatement(String tableName, List<String> values) {
        super(tableName);
        this.values = values;
    }

    

    public List<String> getValues(){
        return this.values;
    }

    public void setTableMetaData(TableMetadata tableMetadata){
        this.tableMetadata = tableMetadata;
    }

    public TableMetadata getTableMetadata(){
        return this.tableMetadata;
    }


}
