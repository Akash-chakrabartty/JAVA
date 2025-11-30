import java.util.Scanner;

public class day_4_1 {
    public static void main(String[] args) {

        @SuppressWarnings("resource")
        Scanner xoxo =new Scanner(System.in);
        int number1,number2,number3,result1,result2,result3;

        System.out.println("Nunber1 =");
        number1=xoxo.nextInt();

        System.out.println("Number2 =");
        number2=xoxo.nextInt();

        System.out.println("Number3 =");
        number3=xoxo.nextInt();

        result1=number1+number2+number3;
        result2=number1*number2*number3;
        result3=number1-number2-number3;

        System.out.println("Result [1] is =" +result1) ;
        System.out.println("Result [2] is ="+result2);
        System.out.println("Result [3] is = "+result3);
    }
}
