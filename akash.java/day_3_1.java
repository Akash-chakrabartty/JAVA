import java.util.Scanner;

public class day_3_1 {

    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner input = new Scanner(System.in);
         int number1, number2, result1, result2,result3,result4, result5;

         System.out.print("Enter 1st number :");
         number1=input.nextInt();
         System.out.println("Enter 2nd number :");
         number2=input.nextInt();

         result1=number1+number2;
         System.out.println("sum = "+result1);

         result2=number1-number2;
         System.out.println("sub ="+result2);

         result3=number1*number2;
         System.out.println("multiplication= "+result3);

         result4=number1/number2;
        System.out.println("division ="+result4);


        result5=number1%number2;
        System.out.println("vagses= "+result5);
}
    
}
