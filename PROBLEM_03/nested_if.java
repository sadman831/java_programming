package PROBLEM_03;

import java.util.Scanner;

public class nested_if {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your grade : ");
        String grade=sc.next();
        sc.nextLine(); // Buffer theke extra space ba newline clear korar jonno
        System.out.print("enter your state of graduation completion(yes/no) : ");
        String graduation= sc.nextLine();
        //using equalsignorecase instead  of equals it will accept both accept small/capital letters randomly
        if(graduation.equalsIgnoreCase("yes"))
        {
            if(grade.equalsIgnoreCase("A") || grade.equalsIgnoreCase("B") || grade.equalsIgnoreCase("C"))
            {
                System.out.println("you will be awarded a medel");
            }
            else if(grade.equalsIgnoreCase("D") || grade.equalsIgnoreCase("E"))
            {
                System.out.println("graduated but not given a medel");
            }
        }
        else System.out.println("failed");
    }
}
