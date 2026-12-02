//package JAVA PROGRAMMING;
import java.util.*;



abstract class Employee{
    String name;
    final int id;
    private int salary;
    Employee(String name,int id,int salary)
    {
        this.name=name;
        this.id=id;
        this.salary=salary;
    }
    void displayInfo()
    {
        System.out.println("name is :"+name);
        System.out.println("id is :"+id);
        System.out.println("salary is :"+salary);
    }
    public int salary()
    {
        return salary;
    }
    abstract void calculateBonus();
}

class Teacher extends Employee{
    String Department;
    Teacher(String name,int id,int salary,String Department)
    {
        super(name,id,salary);
        this.Department=Department;
    }
    void displayInfo()
    {
        System.out.println("name is :"+name);
        System.out.println("id is :"+id);
        System.out.println("salary is :"+salary());
        System.out.println("Department is :"+Department);
    }
    void teach()
    {
        System.out.println("his teaching subject is "+Department);
    }
    void calculateBonus()
    {
        System.out.println("Teacher's bonus is :"+1000);
    }
    void teach(String Subject)
    {
        System.out.println("teaching"+Subject);
    }
}

class Professor extends Teacher{
    String researchArea;
    Professor(String name,int id,int salary,String Department,String researchArea)
    {
        super(name, id, salary, Department);
        this.researchArea=researchArea;
    }
    void displayInfo()
    {
        System.out.println("name is :"+name);
        System.out.println("id is :"+id);
        System.out.println("salary is :"+salary());
        System.out.println("Department is :"+Department);
        System.out.println("Research area "+researchArea);
    }
    void research()
    {
        System.out.println("professor's research area is "+researchArea);
    }
    void calculateBonus()
    {
        System.out.println("Professor's bonus is :"+9000);
    }
}

public class inherit_UEMS {
    public static void main(String[] args) {
        Professor p1=new Professor("Salim", 12345, 103234, "CSE", "Ai revolution");
        p1.displayInfo();
        p1.research();
        p1.teach();
        p1.calculateBonus();
        System.out.println();
        Employee e1;
        e1=new Professor("Habib", 1233, 231243, "SWE", "SRE");
        e1.displayInfo();
        e1.calculateBonus();
        Scanner sc= new Scanner(System.in);
    }
}
