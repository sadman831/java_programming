class Outer{
    class Inner{
        void display()
        {
            System.out.println("non-static nestedc class presented");
            System.out.println("here at first need outer object to create inner object");

        }
    }
}
public class Inner_class {
    public static void main(String[] args) {
        Outer outer=new Outer();
        Outer.Inner inner=outer.new Inner();
        inner.display();
    }
}
