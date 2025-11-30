import java.util.Scanner;
public class oddsum {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        calculateoddSum(n);
    }

    public static void calculateoddSum(int n) {
        int sum=0;
        int i = n;
        while (i>0) {
          if(i%2==1){
           sum =sum+i;
           
            System.out.println("adding value is "+i);
          }
           i--;
        }
        System.out.println("value is :"+sum);
        
    }
}