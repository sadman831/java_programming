class Outer{
    static class Nested{
        void display()
        {
            System.out.println("static nested class presented ");
            System.out.println("here no need  to create an outer object to access inner class essentials and create inner object");
        }
    }
}
public class Static_nested_class {
    public static void main(String[] args) {
        Outer.Nested obj=new Outer.Nested();
        obj.display();
    }
}
