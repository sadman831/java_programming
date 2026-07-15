package PROBLEM_01;

import java.util.Scanner;

public class pos {
    public static void main(String[] args)
    {
        Scanner sad = new Scanner(System.in);
        int num=sad.nextInt();
        if(num>0) System.out.println("positive number");
        else System.out.println("negative number");
    }
}
