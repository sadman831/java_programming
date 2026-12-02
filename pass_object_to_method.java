
class Student{
    String name;
    int roll;
    Student(String name,int roll)
    {
        this.name=name;
        this.roll=roll;
    }
    void display(Student s)
    {
        System.out.println(s.name);
        System.out.println(s.roll);
    }
}

public class pass_object_to_method {
    public static void main(String[] args) {
        Student s1=new Student("Shakib", 222);
        s1.display(s1);
    }
}
