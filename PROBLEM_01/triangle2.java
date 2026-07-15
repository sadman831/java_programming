package PROBLEM_01;

public class triangle2 {
    public static void main()
    {
        double a=5,b=10,c=12;
        double s=(a+b+c)/2.0;
        double e= s*(s-a)*(s-b)*(s-c);
        double area= Math.sqrt(e);
        System.out.println("area of a triangle: "+area);
    }
}
