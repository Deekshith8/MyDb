package queryvalidator.Impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import queryvalidator.QueryValidator;
import statements.Column;
import statements.CreateTableStatement;
import statements.Statement;
import storage.StorageService;
import storage.StorageServiceImpl;

public class CreateQueryValidator implements QueryValidator {

    private static final String TABLE_NAME_REGEX = "^[a-zA-Z_][a-zA-Z0-9_]*$";

    private static final String COLUMN_NAME_REGEX = "^[a-z][a-zA-Z0-9_]*$";


    private StorageService storageService;

    public CreateQueryValidator() {
        storageService = new StorageServiceImpl();
    }


    /**
     * Validates a tableName , columns and data types for a CreateTableStatement.
     * and if table already exists in storage, it throws an exception.
     * 
     *
     */

    @Override
    public boolean validate(Statement s) {

          CreateTableStatement cs =
                (CreateTableStatement) s;

        validateTableName(cs.getTableName());

        validateDuplicateColumns(cs.getColumns());

        validateColumnNamesAndDataTypes(cs.getColumns());

        if (storageService.tableExists(cs.getTableName())) {
            throw new RuntimeException(
                "Table already exists");
        }

        return true;
    }

    private void validateTableName(String tableName) {

        if (tableName == null || tableName.isEmpty()) {
            throw new RuntimeException(
                "Table name cannot be null or empty");
        }

        if (!tableName.matches(TABLE_NAME_REGEX)) {
            throw new RuntimeException(
                "Invalid table name: " + tableName);
        }
        
    }

    private void validateDuplicateColumns(List<Column> columns) {
        Set<String> columnNames = new HashSet<>();
        for (Column column : columns) {
            if (columnNames.contains(column.getColumnName())) {
                throw new RuntimeException(
                    "Duplicate column name: " + column.getColumnName());
            }
            columnNames.add(column.getColumnName());
        }
    }


    private void validateColumnNamesAndDataTypes(List<Column> columns) {
        for (Column column : columns) {
            if (column.getColumnName() == null || column.getColumnName().isEmpty()) {
                throw new RuntimeException(
                    "Column name cannot be null or empty");
            }
            if (!column.getColumnName().matches(COLUMN_NAME_REGEX)) {
                throw new RuntimeException(
                    "Invalid column name: " + column.getColumnName());
            }
            if (column.getDataType() == null) {
                throw new RuntimeException(
                    "Data type cannot be null for column: " + column.getColumnName());
            }

              
        }
    }

}
