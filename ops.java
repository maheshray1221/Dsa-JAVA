public class ops {
    public static void main(String arg[]){
    Student s1 = new Student();
    s1.name = "mahesh";
    }
}
class Student{
    String name;
    int roll;
    Student(String name){
        this.name = name;
    }
    Student(int roll){
        this.roll = roll;
    }
}