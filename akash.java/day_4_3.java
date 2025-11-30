import java.util.Scanner;

public class day_4_3 {
    public static void main(String[] args) {

        @SuppressWarnings("resource")
        Scanner Raj =new Scanner(System.in);
        float num1,num2,num3,num4,result1,result2, result3,result4;

        System.out.println("number1=");
        num1 =Raj.nextFloat();

        System.out.println("number2 =");
        num2 =Raj.nextFloat();

        System.out.println("number3 =");
        num3=Raj.nextFloat();

        System.out.println("number4 =");
        num4=Raj.nextFloat();


        result1=num1*num2*num3*num4;
        result2=num1+num2+num3+num4;
        result3=num1-num2-num3-num4;
        result4=num1%num2;


        System.out.println("result1 ="+result1);
        System.out.println("result 2="+result2);
        System.out.println("result 3="+result3);
        System.out.println("result 42="+result4);




        
    }
    
}
