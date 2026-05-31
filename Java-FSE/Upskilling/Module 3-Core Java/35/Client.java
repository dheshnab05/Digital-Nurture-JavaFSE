import java.net.*;
import java.io.*;

public class Client{

public static void main(String[] args){

try{

Socket s=new Socket("localhost",5000);

BufferedReader br=new BufferedReader(
new InputStreamReader(s.getInputStream()));

PrintWriter pw=new PrintWriter(
s.getOutputStream(),true);

pw.println("Hello from Server");

String reply=br.readLine();

System.out.println("Server: "+reply);

s.close();

}
catch(Exception e){
e.printStackTrace();
}

}
}