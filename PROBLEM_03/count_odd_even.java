package PROBLEM_03;

import java.util.Scanner;

public class count_odd_even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int value=sc.nextInt();
        int value1,odd=0,even=0;
        for(int i=1;i<=value;i++)
        {
            value1=sc.nextInt();
            if(value1 % 2==0) even++;
            else odd++;
        }
        System.out.println("odd numbers : "+odd);
        System.out.println("even numbers : "+even);
    }
}
