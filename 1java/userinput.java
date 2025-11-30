import java.util.Scanner;

public class userinput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your name");
        String name = input.nextLine();
        System.out.println("Good morning "+name);
        System.out.println(name +"also tell me your age");
        int age = input.nextInt();
        System.out.println("your age is: "+age);
        input.close();
    }
    
   
}
