import java.util.*;
public class Main{
public static void main(String []args){
int a,b,result=0;
String choice;
System.out.println("Enter a and b :");
Scanner sc = new Scanner(System.in);
a=sc.nextInt();
b=sc.nextInt();
System.out.println("Enter operation to perform(+,-,*,/):");
choice = sc.next();
switch(choice){
   case "+":
               result = a+b;
               System.out.println("Addition result:"+result);
               break;
  case "-":
             result = a-b;
             System.out.println("Subtraction result:"+result);
             break;
 case "*":
             result = a*b;
             System.out.println("Multiplication result:"+result);
             break;
case "/":
           if(b!=0){
             result = a/b;
             System.out.println("Division result:"+result);
             break;
          }else{
           System.out.println("Division result: Zero Divison Error (Cannot divide by zero)");
           break;
           }
default:
            System.out.println("Invalid operation");
}
}
}         