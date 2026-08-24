
class Cart{
    String name;
    int unitPrice;

    Cart(String name,int unitPrice){
       this.name=name;
       this.unitPrice=unitPrice;
    }

    void display()
    {
        System.out.println("item name is : "+this.name);
        System.out.println("unitPrise of the food : "+this.unitPrice);
    }
}

class Item{
    String name;
    int unitPrice;
    int quantity;

    Item(String name,int unitPrice,int quantity){
        this.name=name;
        this.unitPrice=unitPrice;
        this.quantity=quantity;
    }

    void display()
    {
        System.out.println("Purchased item name is : "+this.name);
        System.out.println("unitPrise of purchased item : "+this.unitPrice);
        System.out.println("quantity of purchase item : "+this.quantity);
    }
    int calculatePrice()
    {
        return unitPrice*quantity;
    }
}

public class sadman {
    public static void main(String[] args) {
        Cart cart1=new Cart("Chips",20);
        Cart cart2=new Cart("Drinks",50);
        Cart[] cart={cart1,cart2};
        for(Cart carts:cart)
        {
            carts.display();
        }
        // for(int i=0;i<cart.length;i++)
        // {
        //     cart[i].display();
        // }
        
        Item item1=new Item("Chips", 20, 4);
        Item item2=new Item("Drinks", 50, 5);
        Item[] item={item1,item2};
        for(Item items:item)
        {
            items.display();
        }
        // for(int i=0;i<item.length;i++)
        // {
        //     item[i].display();
        // }
        int total=item1.calculatePrice()+item2.calculatePrice();
        System.out.println("total purchased price of all items : "+total);
    }
}
