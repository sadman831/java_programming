package PROBLEM_02;

public class print_series {
    public static void main(String[] args) {
        int a=2,sum=0;
        for(int i=1;i<=10;i++)
        {
            System.out.print(a);
            sum+=2;
            if(a<20) System.out.print(",");
            a=a+2;

        }
         System.out.println("  sum : "+sum);
    }
}
