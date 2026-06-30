
import executor.Executor;
import executor.ExecutorImpl;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    
    static Executor executor = new ExecutorImpl();


    static final int PORT = 3301; 

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Database server listening on port " + PORT);


        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected");


            // keep it simple for now, handle one client at a time. We can later make it multi-threaded
            handleClient(clientSocket);
        }
    }

    private static void handleClient(Socket clientSocket) throws IOException {
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(clientSocket.getInputStream())
        );
        PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);

        String query;
        while ((query = reader.readLine()) != null) {
            try {
                long start = System.currentTimeMillis();
                executor.execute(query);
                
                long end = System.currentTimeMillis();

                writer.println("Query executed successfully in : "+ (end - start) + " ms");
            } catch (Exception e) {
                writer.println("Error: " + e.getMessage());
            }
        }
        clientSocket.close();
    }
}