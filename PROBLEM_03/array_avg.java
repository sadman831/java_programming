package PROBLEM_03;

import java.util.Scanner;

public class array_avg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[] numbers=new int[n];
        int sum=0;
        for(int i=0;i<n;i++)
        {
            numbers[i]=sc.nextInt();
            sum+=numbers[i];
        }
        double avg=(double)sum/n;
        System.out.println("average of array elements : "+avg);

    }
    
}

// public class ProductSearch {

//     // ==========================================
//     // METHOD 1: Search by Category only
//     // ==========================================
//     // We give the method one word (String) representing the category.
//     public void filterProducts(String category) {
//         System.out.println("Looking for category: " + category);
//     }

//     // ==========================================
//     // METHOD 2: Search by Price Range only
//     // ==========================================
//     // We give the method two numbers (doubles) for the lowest and highest price.
//     public void filterProducts(double minPrice, double maxPrice) {
//         System.out.println("Looking for prices between $" + minPrice + " and $" + maxPrice);
//     }

//     // ==========================================
//     // METHOD 3: Search by Brand only
//     // ==========================================
//     // NOTE FOR BEGINNERS: We already have a method that takes a single String (Method 1).
//     // Java gets confused if we try to make another method with just one String. 
//     // To fix this, we add a simple "true/false" (boolean) flag to make this method look different!
//     public void filterProducts(String brand, boolean isBrand) {
//         System.out.println("Looking for brand: " + brand);
//     }

//     // ==========================================
//     // METHOD 4: Search by Category AND Price Range
//     // ==========================================
//     // We combine a String (category) and two numbers (prices).
//     public void filterProducts(String category, double minPrice, double maxPrice) {
//         System.out.println("Looking for category: " + category + " | Price: $" + minPrice + " to $" + maxPrice);
//     }

//     // ==========================================
//     // METHOD 5: Search by Category, Price Range, AND Brand
//     // ==========================================
//     // We give the method all the information at once!
//     public void filterProducts(String category, double minPrice, double maxPrice, String brand) {
//         System.out.println("Looking for category: " + category + " | Price: $" + minPrice + " to $" + maxPrice + " | Brand: " + brand);
//     }

//     // ==========================================
//     // MAIN METHOD: This is where we run our code!
//     // ==========================================
//     public static void main(String[] args) {
        
//         // Step 1: Create a "copy" (object) of our ProductSearch class so we can use it.
//         ProductSearch searchTool = new ProductSearch();
        
//         System.out.println("--- Starting Search Tests ---");

//         // Step 2: Test Method 1 (Category)
//         searchTool.filterProducts("Electronics");

//         // Step 3: Test Method 2 (Price)
//         searchTool.filterProducts(50.00, 200.00);

//         // Step 4: Test Method 3 (Brand) -> Notice we pass "true" to trigger the brand method!
//         searchTool.filterProducts("Nike", true);

//         // Step 5: Test Method 4 (Category + Price)
//         searchTool.filterProducts("Shoes", 80.00, 150.00);

//         // Step 6: Test Method 5 (Everything)
//         searchTool.filterProducts("Laptops", 800.00, 2000.00, "Apple");
//     }
// }

// class Car {
//     String name;
//     String model;
    
//     // Static variable to keep track of total cars created across all instances
//     static int numberOfCars = 0; 

//     // Constructor
//     public Car(String name, String model) {
//         this.name = name;
//         this.model = model;
//         numberOfCars++; // Increment the total car count
        
//         // Prints immediately upon creation without needing an extra method call
//         System.out.println("You have created a car of model : " + this.model);
//     }
// }

// public class CarShowroom {
//     public static void main(String[] args) {
        
//         System.out.println("--- Welcome to the Car Showroom ---");
        
//         // Creating new cars
//         Car car1 = new Car("Toyota", "Corolla");
//         Car car2 = new Car("Honda", "Civic");
//         Car car3 = new Car("Ford", "Mustang");
        
//         System.out.println("-----------------------------------");
        
//         // Showing the total number of cars to the showroom owner
//         System.out.println("Total number of cars in the showroom: " + Car.numberOfCars);
//     }
// }