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
