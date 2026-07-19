package PROBLEM_03;

import java.util.Scanner;

public class nested_if_bonus {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("target sales : ");
        int target_sales= sc.nextInt();
        System.out.print("attendence : ");
        int attendence= sc.nextInt();
        if(target_sales==95)
        {
            if(attendence==100) System.out.println("60% bonus");
            else if(attendence==90) System.out.println("40% bonus");
        }
        else if(target_sales==80)
        {
            if(attendence==100) System.out.println("40% bonus");
            else if(attendence==90) System.out.println("20% bonus");
        }
        else System.out.println("5% bonus");
    }
}
