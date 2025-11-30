import java.util.Scanner;
public class odds {
    
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        calculateoddSum(n);
    }

    public static void calculateoddSum(int n) {
        int sum=0;
        int i=1;
        while(i<=n){
            sum=sum+i;
            System.out.println("the adding value is "+i);
            i=i+2;
        }
        
        //System.out.println("the adding value is "+i);
            System.out.println("the total value is "+sum);
    }
    //System.out.println("the total value is "+sum);
}

