package fileStorage;

import java.nio.file.Paths;

public class PathsUtil {

    private static final String DATA_DIR = Paths.get(System.getProperty("user.dir"), "data").toString();

    private static final String DATA_FILE_PREFIX = "_data";

    private static final String METADATA_FILE_PREFIX = "_metadata";


    public static String getDataFilePath(String tableName){
        return Paths.get(DATA_DIR , tableName, tableName + DATA_FILE_PREFIX).toString();
    }

    public static String getMetadataFilePath(String tableName){
        return Paths.get(DATA_DIR , tableName, tableName + METADATA_FILE_PREFIX).toString();
    }

    public static String getTableDirPath(String tableName){
        return Paths.get(DATA_DIR , tableName).toString();
    }
    
}
