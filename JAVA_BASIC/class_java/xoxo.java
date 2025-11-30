import java.util.Scanner;

public class xoxo {
   
    public static void main(String[]args){
        int first_number=first();
        int second_number=first();
        //int max=total(first_number,second_number);
        System.out.println("the total value is :"+total(first_number,second_number));
    
    }
    public static int first_number(int n,int m){
        return n+m;
    }
    public static int first(){
        Scanner input=new Scanner(System.in);
        System.out.println("please Enter a number");
        int number=input.nextInt();
        return number;
       
    }
    public static int total(int n,int m){
        //int addd=n+m;
        return n+m;
        }
   
}

