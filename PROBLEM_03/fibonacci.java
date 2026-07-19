package PROBLEM_03;

import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),n;
        for(int i=1;i<=6;i++)
        {
            System.out.print(a+" ");
            System.out.print(b+" ");
            n=a+b;
            a=n;
            b=b+n;
        }  
    }
}
