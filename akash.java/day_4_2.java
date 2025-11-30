import java.util.Scanner;

public class day_4_2 {
    public static void main(String[] args) {
        
        @SuppressWarnings("resource")
        Scanner akash =new Scanner(System.in);
        int num1,num2,result1,result2,result3;


        System.out.println("Number 1 =");
        num1 = akash.nextInt() ;

        System.out.println("Number 2 =");
        num2 = akash.nextInt();

        result1=num1*num2;
        result2=num1-num2;
        result3=num1*num2;
        System.err.println("result1="+result1);
        System.err.println("result2="+result2);
        System.err.println("result3="+result3);

        
        
        
        
        




        

    }
}
