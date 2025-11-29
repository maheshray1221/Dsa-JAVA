public class OOPS{
public static void main (String arg[]){
     Student s = new Student();
     s.name = "mahesh";
     System.out.println(s.name);
}
}
class Student {
   String name;
 Student(){
   System.out.println(" call student");
 }
}
