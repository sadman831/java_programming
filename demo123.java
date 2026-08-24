class Demo{
    int x;
    //instance initializer block
    {
        x=10;
    }
    Demo(int z)
    {
        this.x=z;
    }
    //static initializer block...it will be executed first before main mathod
    static{
        int x=40;
        System.out.println(x);
        System.out.println("static executed");
    }
    static{
        int x=400;
        System.out.println(x);
        System.out.println("static2 executed");
    }
    
    
}

public class demo123 {
    public static void main(String[] args) {
        Demo d1=new Demo(1000);
        System.out.println("d1 object execution "+d1.x);

    }
}
