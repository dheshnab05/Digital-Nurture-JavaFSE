import java.util.*;

public class Main{
public static void main(String[] args){

Scanner sc=new Scanner(System.in);
Random r=new Random();

int randomNumber=r.nextInt(100)+1;
int guess;
System.out.println("Guess a number between 1 and 100");
while(true){
System.out.println("Enter your guess:");
guess=sc.nextInt();
if(guess>randomNumber){
System.out.println("Too high");
}
else if(guess<randomNumber){
System.out.println("Too low");
}
else{
System.out.println("Correct! You guessed the number.");
break;
}
}
}
}