package PROBLEM_04;

class Product{
    public void filterproduct(int initial,int last)
    {
        System.out.println("prize range is "+initial+" - "+last);
    }
    public void filterproduct(Catagory catagory)
    {
        System.out.println("catagory name is "+catagory.cat_name);
    }
    public void filterproduct(Brand brand)
    {
        System.out.println("brand name is "+brand.brand_name);
    }
    public void filterproduct(Catagory catagory,int initial,int last)
    {
        System.out.println("catagory , prizelow, prizehigh is "+catagory.cat_name+","+initial+last);
    }
}
class Catagory{
    String cat_name;
    public Catagory(String cat_name)
    {
        this.cat_name=cat_name;
    }
}
class Brand{
    String brand_name;
    public Brand(String brand_name)
    {
        this.brand_name=brand_name;
    }
}
public class Platform {
    public static void main(String[] args) {
        Product p1=new Product();
        Catagory catagory=new Catagory("electronics");
        Brand brand=new Brand("Apple");
        p1.filterproduct(catagory);
        p1.filterproduct(100,500);
        p1.filterproduct(brand);
        p1.filterproduct(catagory,100,500);


        

        
    }
}
