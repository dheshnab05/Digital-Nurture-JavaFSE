import java.util.*;
public class Main{
public static void main(String []args){
String str;
Scanner sc = new Scanner(System.in);
System.out.println("Enter a string:");
str = sc.next();
StringBuilder sb = new StringBuilder(str);
System.out.println("Reversed String:"+sb.reverse());
}
}