import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("welcome to our calculator");
        System.out.println("enter your first number");
        int firstnum=input.nextInt();
        System.out.println("now please enter the second number");
        int secondnum = input.nextInt();
        int SUM=firstnum+secondnum;
        System.out.println("the sum is :"+SUM);
    }
}