package PROBLEM_03;

import java.util.Scanner;

public class reverce_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter lenght for array : ");
        int n=sc.nextInt();
        int[] array=new int[n];
        System.out.print("array list : ");
        for(int i=0;i<n;i++)
        {
            array[i]=sc.nextInt();
        }
        for(int i=0;i<n/2;i++)
        {
           int temp=array[i];
           array[i]=array[n-1-i];
           array[n-1-i]=temp;
        }
        System.out.print("reverse array : ");
        for(int i=0;i<n;i++)
        {
           System.out.print(array[i]+" ");
        }
    }
}
