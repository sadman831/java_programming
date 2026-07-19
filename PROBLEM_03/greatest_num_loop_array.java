package PROBLEM_03;

import java.util.Scanner;

public class greatest_num_loop_array {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int[] numbers=new int[n];
        int max=0;
        for(int i=0;i<n;i++)
        {
            numbers[i]=sc.nextInt();
            if(max<numbers[i]) max=numbers[i];
        }
        System.out.println("Greatest number of a series : "+max);
    }
}
