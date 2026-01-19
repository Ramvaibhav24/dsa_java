package oops;
class Student1 {
    String name;
    int age;
    Student1(){
        System.out.println("constructor called");
    }
    public void pinfo(String name){
        System.out.println(name);
    }
    public void pinfo(int age){
        System.out.println(age);
    }
    public void pinfo(String name,int age){
        System.out.println(name+" "+age);
    }
}
public class polymorphism {

    public static void main(String[] args) {
        Student1 s1=new Student1();
        s1.pinfo("karan");
        s1.pinfo(90);
        s1.pinfo("Karan",19);
    }
    
    
}
