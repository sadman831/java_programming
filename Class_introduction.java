class box{
    double length;
    double weight;
    double height;
}

public class Class_introduction {
    public static void main(String[] args) {
        box mybox=new box();
        double volume;
        mybox.length=12.4;
        mybox.weight=10;
        mybox.height=6;

        volume=mybox.length*mybox.height*mybox.weight;
        System.out.println("volume of the object : "+volume);

    }
}
