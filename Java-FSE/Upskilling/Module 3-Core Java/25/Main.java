import java.util.*;

public class Main{
public static void main(String[] args){

Scanner sc=new Scanner(System.in);

HashMap<Integer,String> map=new HashMap<>();

System.out.println("Enter number of students:");
int n=sc.nextInt();
sc.nextLine();

for(int i=0;i<n;i++){

System.out.println("Enter ID:");
int id=sc.nextInt();
sc.nextLine();

System.out.println("Enter Name:");
String name=sc.nextLine();

map.put(id,name);

}

System.out.println("Enter ID to search:");
int searchId=sc.nextInt();

if(map.containsKey(searchId)){
System.out.println("Name: "+map.get(searchId));
}
else{
System.out.println("ID not found");
}

}
}