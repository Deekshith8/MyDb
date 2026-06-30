package statements;

import java.util.List;

public class CreateTableStatement extends Statement {

    private final List<Column> columns;

    public CreateTableStatement(String tableName, List<Column> columns) {
        super(tableName);
        this.columns = columns;
    }

    public List<Column> getColumns() {
        return columns;
    }

}
