// //real sample

// class Item{
//     String name;
//     int unitPrice;
//     int quantity;
//     public Item(String name, int unitPrice, int quantity){
//         this.name = name;
//         this.unitPrice = unitPrice;
//         this.quantity = quantity;
//     }

//     void display(){
//         System.out.println("Purchased item : " + name);
//         System.out.println("Price per unit of the item : " + unitPrice);
//         System.out.println("Purchased Quantity of the item : " + quantity);
//         System.out.println("*******************");
//     }

//     int calculatePrice(){
//         return unitPrice*quantity;
//     }
// }


// class Cart {
//     String name;
//     int unitPrice;

//     public Cart(String name, int unitPrice){
//         this.name = name;
//         this.unitPrice = unitPrice;
//     }

//     void display(){
//         System.out.println(name + " added in the cart.");
//         System.out.println("Price per unit: " + unitPrice);
//     }

// }

// public class real_sample {

//     public static void main(String[] args) {
//         Cart c1 = new Cart("Chips", 20);
//         Cart c2 = new Cart("Drinks", 50);
//         Cart[] carts = {c1, c2};
//         for(Cart item : carts){
//             item.display();
//             System.out.println("*******************");
//         }
//         Item i1 = new Item("Chips", 20, 4);
//         Item i2 = new Item("Drinks", 50, 5);

//         Item[] items = {i1, i2};
    
//         for(Item item: items){
//             item.display();
//             System.out.println("Total Price of Chips : " + item.calculatePrice());
//             System.out.println("*******************");
//         }

//         System.out.println("Total purchased price: " + (i1.calculatePrice()+i2.calculatePrice()));
//         System.out.println("*******************");
//     }    
// }
