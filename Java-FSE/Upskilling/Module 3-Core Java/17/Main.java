class Car{

String make;
String model;
int year;

void displayDetails(){
System.out.println("Make: "+make);
System.out.println("Model: "+model);
System.out.println("Year: "+year);
}
}
public class Main{
public static void main(String[] args){
Car c1=new Car();
c1.make="Honda";
c1.model="Civic";
c1.year=1942;

c1.displayDetails();

}
}