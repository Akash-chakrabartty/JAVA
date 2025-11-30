import java.util.Scanner;

public class returntype {
    public static void main(String[] args) {
        
        wishing();
        int first_number=read();
        int second_number=read();
        //int total=first_number+second_number;
       int total=sum(first_number,second_number);
        System.out.println("the total value is ="+total);
    }
    public static int read(){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your number:");

        int n=input.nextInt();
        return n;
    }
    
    public static void wishing()
    {
        System.out.println("welcome in our calculator:");
    }

   public static int sum(int first_number,int second_number){
    int add= first_number+second_number;
    return add;
   }
}
