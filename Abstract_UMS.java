abstract class Student{
    String name;
    int id;
    int fee;
    Student(String name,int id,int fee)
    {
        this.name=name;
        this.id=id;
        this.fee=fee;
    }
    abstract int calculate_fee();
    void displayInfo()
    {
        System.out.println("student name :"+name);
        System.out.println("student id :"+id);
        System.out.println("fees"+calculate_fee());
    }
}

class RegularStudent extends Student{
    RegularStudent(String name,int id,int fee)
    {
        super(name,id,fee);
    }
    int calculate_fee()
    {
        return fee;
    }

}

class ScholarshipStudent extends Student{
    ScholarshipStudent(String name,int id,int fee)
    {
        super(name, id,fee);
    }
    int calculate_fee()
    {
        return fee-1000;
    }
}

public class Abstract_UMS {
    public static void main(String[] args) {
        RegularStudent s1=new RegularStudent("sadman shakib", 12345, 2000);
        ScholarshipStudent s2=new ScholarshipStudent("Rabab", 12354, 2000);
        s1.displayInfo();
        s2.displayInfo();

    }
}
