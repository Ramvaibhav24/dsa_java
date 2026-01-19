package oops;
class pen{
    String color;
    String type;

    public void write(){
        System.out.println("writing");
    }
    public void pcolor(String color){
        this.color=color;
        System.out.println(color);
    }
}
class Student{
    String name;
    int age;
    Student(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("constructor called");
    }
    public void printinfo(){
        System.out.println(name);
        System.out.println(age);
    }
}
public class oops {
    public static void main(String[] args) {
        pen pen1=new pen();
        pen1.color="blue";
        pen1.type="gel";
        pen1.write();
        pen1.pcolor("blue");
        pen pen2=new pen();
        pen2.type="ball";
        System.out.println(pen2.type);
        pen2.pcolor("black");
        
        Student s1=new Student("karan",19);
        s1.printinfo();

    }
}
