import java.util.*;

public class Main{
public static void main(String[] args){

List<String> list=new ArrayList<>();

list.add("Blue");
list.add("Red");
list.add("Yellow");
list.add("Orange");

Collections.sort(list,(a,b)->a.compareTo(b));

System.out.println(list);

}
}