import java.util.Scanner;

public class while_loops {
    public static void main(String[]arg)
    {
     //  int n =1;
     // while(n<=10)
     // {
     //     System.out.println(n);
     //     n=n+1;
     // }


     
    //     int m=500;
    //     while(m>=260)
    //     {
    //         System.out.println(m);
    //         m=m-1;
    //     }
    Scanner input=new Scanner(System.in);
        int i=0;
        while(i<5)
        {
            System.out.println("please enter your number");
            int count=input.nextInt();
            System.out.println("the number is "+count);
            i++;

        }
        


    }
}
