import java.lang.reflect.*;

class Sample{
public void show(){
System.out.println("Hello hi");
}

public void display(int n){
System.out.println("Number: "+n);
}
}

public class Main{
public static void main(String[] args){
try{
Class<?> c=Class.forName("Sample");
Method methods[]=c.getDeclaredMethods();
System.out.println("Methods in Sample class:");
for(Method m:methods){
System.out.println("Method Name: "+m.getName());
Parameter params[]=m.getParameters();
for(Parameter p:params){
System.out.println("Parameter: "+p.getType().getName());
}
}
Object obj=c.getDeclaredConstructor().newInstance();
Method method=c.getMethod("show");
method.invoke(obj);
}
catch(Exception e){
e.printStackTrace();
}
}
}