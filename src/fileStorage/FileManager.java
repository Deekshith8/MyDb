package fileStorage;

import fileStorage.model.FileHeader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FileManager {

     private static final String DATA_DIR = Paths.get(System.getProperty("user.dir"), "data").toString();


      public FileManager() {
        // Ensure data directory exists when FileManager is created
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize FileManager", e);
        }
    }

    public void createdir( String path) {
        
        Path tablePath = Paths.get(path);

        try {
           Files.createDirectories(tablePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create table directory", e);
        }
    }


    public void createFile( String path) {
        Path filePath = Paths.get(path);
        try {
            Files.createFile(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create file: " + path, e);
        }
    }


    /**
     * This method creates a file with the given content. It is used to create the metadata file for a table, where the content is the metadata information of the table.
     * @param directory
     * @param tableName
     * @param fileName
     * @param content
     */
    public void createIfNotExistAndWriteContent( String path, String content) {
        Path filePath = Paths.get(path);
        try {
            Files.writeString(filePath, content , StandardOpenOption.CREATE , StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create file: " + path, e);
        }
    }


     public void createIfNotExistAndWriteContent( String path, ByteBuffer content) {
        Path filePath = Paths.get(path);
       try (FileChannel channel = FileChannel.open(
        filePath,
        StandardOpenOption.CREATE,
        StandardOpenOption.WRITE,
        StandardOpenOption.APPEND)){

            while(content.hasRemaining()){
                channel.write(content);
            }

        }catch (IOException e) {
            throw new RuntimeException("Failed to create file: " + path, e);
        }
    }

    



    public List<String>  readFile(String tableName , String fileName){

        Path filepath = Paths.get(DATA_DIR,tableName.trim(),fileName.trim());
         List<String> allLines = new ArrayList<>();
        try {
           allLines =  Files.readAllLines(filepath);
        } catch(NoSuchFileException e){
            throw new RuntimeException("No such file exists: " + fileName , e);
        } catch (IOException e) {
            throw new RuntimeException("failed to read file: " + fileName , e);
        } 

        return allLines;
    }



     public boolean dirExists( String path) {
        Path tablePath = Paths.get(path);
        return Files.exists(tablePath);
    }

    public boolean deleteDir(String... tableName) throws IOException{
       Path dirPath = Paths.get(DATA_DIR, tableName);
      Files.walk(dirPath)
          .sorted(Comparator.reverseOrder())
          .forEach(path -> {
                try {
                   Files.delete(path);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
           });
       return true;
    }

    public ByteBuffer readFileInBuffer(String tableName , String fileName) {
        
        Path filepath = Paths.get(DATA_DIR, tableName , fileName);

        long fileSize = 4096;

        try {
            fileSize = Files.size(filepath);
        } catch (IOException e) {
             throw new RuntimeException("Error reading file: "+  fileName);
        }
        ByteBuffer buffer = ByteBuffer.allocate((int)fileSize);

        try(FileChannel channel = FileChannel.open(filepath,  
            StandardOpenOption.READ)) {

          channel.read(buffer);
            
            
        } catch (IOException e) {

            throw new RuntimeException("Error reading file: "+  fileName);
        } catch(Exception e){
            
            System.out.println("Error while reading file: " + e.getClass());
            throw new RuntimeException("Error while reading file: "+ fileName);
        }

        return buffer.flip();
    }


    public FileHeader getDataFileHeaders(String path){
        
        ByteBuffer buffer = readFileFromOffsetTo(path, 0 , 4);

        int noOfPages = buffer.getInt(0);

        return new FileHeader(noOfPages);
    }


    public ByteBuffer readFileFromOffsetTo(String path , int offset , int length){
          
        Path filePath = Paths.get(path);

        ByteBuffer buffer = ByteBuffer.allocate(length);

        try(FileChannel channel = FileChannel.open(filePath, StandardOpenOption.READ)){

            channel.read(buffer, offset);
        } catch (IOException e) {
            throw new RuntimeException("Error while reading file: "+  path);
        }
        return buffer.flip();
    }


    public ByteBuffer writeFileFromOffset(String path , long offset , ByteBuffer buffer){

        buffer.flip();
        Path filePath = Paths.get(path);

        try(FileChannel channel = FileChannel.open(filePath, StandardOpenOption.WRITE)){
            while(buffer.hasRemaining()){
                channel.write(buffer, offset);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error while writing file: "+  path);
        }
        return buffer.flip();
    }

}
