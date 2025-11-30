import java.util.Scanner;

public class multiplicationtable {
    public static void main(String[]args){
        System.out.print(" Please Enter your number :");
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
         MultiplicationTable(n);
    }
    public static void MultiplicationTable(int n){
        int i=1;
        while(i<=10){
           System.out.println(n+" x "+i+" = "+(n*i)); 
            i++;
        }
    }
}
