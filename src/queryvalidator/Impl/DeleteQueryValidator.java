package queryvalidator.Impl;

import queryvalidator.QueryValidator;
import statements.Column;
import statements.DataType;
import statements.DeleteStatement;
import statements.Statement;
import statements.TableMetadata;
import storage.StorageService;
import storage.StorageServiceImpl;

public class DeleteQueryValidator implements  QueryValidator {

    private StorageService storageService;

    public DeleteQueryValidator(){
        this.storageService = new StorageServiceImpl();
    }

    @Override
    public boolean validate(Statement s) {

         if(!storageService.tableExists(s.getTableName())) {
            throw new RuntimeException(
                "Table does not exist");
        }
         
        // get metadata for the table from storage and validate columns and values
        TableMetadata metadata = storageService.getTableMetadata(s.getTableName());

        // check for condition present in DeletStatement  and check if column is present in table 
         
        DeleteStatement deleteStatement = (DeleteStatement) s;

        deleteStatement.setTableMetadata(metadata);

        String condition  = deleteStatement.getCondition();

        if(condition != null && !condition.isEmpty()){
            String[] conditionParts = condition.split("=");
            String columnName = conditionParts[0].trim();
            Column column = metadata.getColumnByName(columnName);
            if(column == null){
                throw new RuntimeException("Column " + columnName + " does not exist in table " + s.getTableName());
            }

            deleteStatement.setConditionColName(columnName);
            deleteStatement.setConditionColValue(parseValue(conditionParts[1].trim() , column.getDataType()));
            deleteStatement.setConditionColDataType(column.getDataType());
        }

        
        return true;
    }


    private Object parseValue(String value , DataType dataType){
        
        switch (dataType) {
            case INT:
                return Integer.parseInt(value);
            case STRING:
                return value;
            case FLOAT:
                return Float.parseFloat(value);
            case BOOLEAN:
                return Boolean.parseBoolean(value);
            default:
                throw new IllegalArgumentException("Unsupported data type: " + dataType);
        }
    }

}
