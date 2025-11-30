import java.util.Scanner;
public class factorial {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Please Enter your number:");
        int n=input.nextInt();
       int total= factorials(n); 
        System.out.println("the total value is :"+total);
    }
    public static int factorials(int n){
        int i = n;
        int sum=1;
        while(i>0){
            sum=sum*i;
             System.out.println("the mulpiple number is "+i+"x");
            i--;
        //System.out.println("the mulpiple number is "+i+"x");
        }
        return sum;
    }
   // System.out.println("the total value is :"+total);
}
