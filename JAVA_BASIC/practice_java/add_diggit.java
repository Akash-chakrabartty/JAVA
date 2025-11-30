import java.util.Scanner;
public class add_diggit {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Please Enter your number:");
        int n=input.nextInt();

        int total=add_value(n);
        System.out.println("the  total value is "+total);




 }
    public static int add_value(int n){
        int i=n;
        int m;
        int o=0;
        while(i>0){
           m= i%10;
           i=i/10;
           System.out.println("the addig value is :"+m);
            o=o+m;
        }
        return o;
    }


}
