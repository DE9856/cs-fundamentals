//TS.java
import java.net.*;
import java.io.*;
import java.util.*;

public class TS{
  public static void main(String[] args) throws Exception {
    ServerSocket serversocket = new ServerSocket(5000);
    while(true){
      Socket socket = serversocket.accept();
      Scanner input = new Scanner(socket.getInputStream());
      PrintStream output = new PrintStream(socket.getOutputStream());
      File file = new File(input.nextLine());
      if(file.exists()){
        Scanner reader = new Scanner(file);
        while(reader.hasNextLine())
          output.println(reader.nextLine());
      }
      else
        output.println("File not Found");
      socket.close();
    }
  }
}


//TC.java
import java.util.*;
import java.io.*;
import java.net.*;

public class TC{
  public static void main(String[] args) throws Exception{
    Scanner sc = new Scanner(System.in);
    Socket socket = new Socket("localhost",5000);
    System.out.println("Enter Filename: ");
    String filename = sc.nextLine();
    PrintStream output = new PrintStream(socket.getOutputStream());
    output.println(filename);
    Scanner input = new Scanner(socket.getInputStream());
    while(input.hasNextLine())
      System.out.println(input.nextLine());
    socket.close();
  }
}
