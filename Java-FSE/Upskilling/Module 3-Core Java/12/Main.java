public class Main{

int add(int a,int b){
return a+b;
}

double add(double a,double b){
return a+b;
}

int add(int a,int b,int c){
return a+b+c;
}

public static void main(String[] args){

Main obj=new Main();

System.out.println("Sum of two integers: "+obj.add(15,20));
System.out.println("Sum of two doubles: "+obj.add(14.5,7.5));
System.out.println("Sum of three integers: "+obj.add(15,20,25));

}
}