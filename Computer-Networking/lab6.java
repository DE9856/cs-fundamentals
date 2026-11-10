//Server Code First
//Name this TCPFileServer.java
import java.io.*;
import java.net.*;

public class TCPFileServer{
    public static void main(String[] args){
        final int PORT = 5000;
        try (ServerSocket serversocket = new ServerSocket(PORT)){
            System.out.println("Server started on port: "+PORT);
            while (true){
                Socket clientsocket = serversocket.accept();
                System.out.println("Client Connected: "+clientsocket.getInetAddress());
                try(
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientsocket.getInputStream()));
                    BufferedWriter out = new BufferedWriter(new OutputStreamWriter(clientsocket.getOutputStream()));
                ){
                    String fileName = in.readLine();
                    System.out.println("Requested File: "+fileName);
                    File file = new File(fileName);
                    if(file.exists() && !file.isDirectory()){
                        out.write("FOUND\n");
                        out.flush();
                        BufferedReader filereader = new BufferedReader(new FileReader(file));
                        String line;
                        while ((line = filereader.readLine())!=null)
                            out.write(line+"\n");
                        filereader.close();
                    }
                    else{
                        out.write("ERROR: File Not Found\n");
                    }
                    out.flush();
                }
                catch(IOException e){
                    System.err.println("Error handling client: "+e.getMessage());
                }
                finally{
                    clientsocket.close();
                    System.out.println("Connection Closed");
                }
            }
        }
        catch(IOException e){
            System.err.println("Server error: "+e.getMessage());
        }
    }
}


//Client Code Next
//Name this TCPFileClient.java
import java.io.*;
import java.net.*;
import java.util.*;

public class TCPFileClient{
    public static void main(String[] args){
        final String SERVER_IP = "localhost";
        final int SERVER_PORT = 5000;
        try(
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            Scanner sc = new Scanner(System.in);
        ){
            System.out.println("Enter the filename to request: ");
            String filename = sc.nextLine();
            out.write(filename+"\n");
            out.flush();
            String response = in.readLine();
            if("FOUND".equals(response)){
                System.out.println("File Contents: ");
                String line;
                while((line = in.readLine())!=null)
                    System.out.println(line);
            }
            else
                System.out.println(response);
        }
        catch(IOException e){
            System.err.println("Client error: "+e.getMessage());
        }
    }
}
