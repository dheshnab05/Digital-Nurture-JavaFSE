import java.util.*;
import java.util.stream.*;

record Person(String name,int age){}
public class Main{
public static void main(String[] args){
List<Person> people=List.of(
new Person("John",20),
new Person("Sam",15),
new Person("David",25)
);
System.out.println("Age >= 18");
people.stream()
.filter(p->p.age()>=18)
.forEach(System.out::println);

}
}