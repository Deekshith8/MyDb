package parser;

import java.util.ArrayList;
import java.util.List;
import statements.Column;
import statements.CreateTableStatement;
import statements.DataType;
import statements.DeleteTableStatement;
import statements.InsertStatement;
import statements.SelectStatement;
import statements.Statement;
import statements.DeleteStatement;

public class SqlParserUtil {


//private static Set<String> allowedDataTypes = new HashSet<>(Arrays.asList("INT", "STRING", "FLOAT", "BOOLEAN"));


    
    public static Statement parseSql(String sql) {

            if (sql.toLowerCase().startsWith("create table")) {
               return parseCreateTableStatement(sql);
            }

             if (sql.toLowerCase().startsWith("insert into")) {
                return parseInsertStatement(sql);
            }

             if (sql.toLowerCase().startsWith("delete table")) {
                return parseDeleteTableStatement(sql);
            }

            if (sql.toLowerCase().startsWith("delete from")) {
                return parseDeleteStatement(sql);
            }


             if (sql.toLowerCase().startsWith("select")) {
                return parseSelectStatement(sql);
            }
            
           
          throw new UnsupportedOperationException("Unsupported query type: " + sql);

    }


  private static CreateTableStatement parseCreateTableStatement(String sql) {

    // validate Syntax (sql) 

    sql = sql.trim();

    int start = sql.indexOf("(");
    int end = sql.lastIndexOf(")");

    String tablePart = sql.substring(0, start).trim();
    String columnPart = sql.substring(start + 1, end).trim();

    String[] tableTokens = tablePart.split("\\s+");

    // for now we assume the query is always in correct format, 
    // so table name is always the 3rd token , we can change later 

    String tableName = tableTokens[2]; 
    List<Column> columns = new ArrayList<>();
    

    String[] columnDefs = columnPart.split(",");

    for (String columnDef : columnDefs) {
        
        String[] columnTokens = columnDef.trim().split("\\s+");

        String columnName = columnTokens[0]; 
        String dataType = columnTokens[1];

        DataType columnDataType = DataType.fromString(dataType.trim());// validate data type

        columns.add(new Column(columnName.trim(), columnDataType));
    }

    // add default id column if not provided by client

    return new CreateTableStatement(tableName, columns);
 }


   private static InsertStatement parseInsertStatement(String sql) {

    sql = sql.trim();

    int valuesIndex = sql.toUpperCase().indexOf("VALUES");

    String beforeValues = sql.substring(0, valuesIndex).trim();
    String afterValues = sql.substring(valuesIndex + "VALUES".length()).trim();

    String[] tokens = beforeValues.split("\\s+");

    String tableName = tokens[2];

    int start = afterValues.indexOf("(");
    int end = afterValues.lastIndexOf(")");

    String valuesPart = afterValues.substring(start + 1, end);

    String[] rawValues = valuesPart.split(",");

    List<String> values = new ArrayList<>();

    for (String value : rawValues) {

        value = value.trim();

        values.add(value);
    }

    return new InsertStatement(tableName, values);
}

   //
    private static DeleteTableStatement parseDeleteStatement(String sql) {

    sql = sql.trim();

    String upper = sql.toUpperCase();

    int whereIndex = upper.indexOf("WHERE");

    String beforeWhere = sql.substring(0, whereIndex).trim();
    String afterWhere = sql.substring(whereIndex + "WHERE".length()).trim();

    String[] tokens = beforeWhere.split("\\s+");

    String tableName = tokens[2];

    // String[] conditionParts = afterWhere.split("="); 

    // String columnName = conditionParts[0].trim();

    // String value = conditionParts[1].trim();

    // Object conditionValue;

    // if (value.startsWith("'") && value.endsWith("'")) {
    //     conditionValue = value.substring(1, value.length() - 1);
    // } else {
     //   conditionValue = Integer.parseInt(value); // for simplicity, 
        // we assume condition value is always an integer. In real implementation, we should determine the data type and parse accordingly.
   // }

    return new DeleteStatement(
            tableName , afterWhere);
}


    private static DeleteTableStatement parseDeleteTableStatement(String sql){

        sql = sql.trim();


        String[] tokens = sql.split("\\s+");

        if(tokens.length > 3) throw new RuntimeException("Invalid Query");
            String tableName = tokens[2];

         if(tableName.charAt(0) == '\'' && tableName.charAt(tableName.length()-1) == '\'' ){
                 tableName  = tableName.substring(1,tableName.length()-2 );
        }
        return new DeleteTableStatement(tableName);
    }

    private static SelectStatement parseSelectStatement(String sql) {

      sql = sql.trim();

      String[] tokens = sql.split("\\s+");

      if (!"*".equals(tokens[1])) {
        throw new RuntimeException("Only SELECT * supported");
      }

      String tableName = tokens[3];

      return new SelectStatement(tableName.trim());
    }

}
