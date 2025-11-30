import java.util.Scanner;
public class LCM {
    public static void main(String[] args) {
        System.out.println("please enter your 1st number :");
        Scanner input =new Scanner(System.in);
        int number1 = input.nextInt();
        System.out.println("please enter your 2nd number :");
        int number2=input.nextInt();

        int LCM=tukus(number1,number2);
        System.out.println("The LCM is :"+LCM);



    }
        public static int tukus(int number1,int number2){
                int max=number1*number2;
                int i=1;
                while(i<=max){
                    int sim1=max%number1;
                    int sim2=max%number2;
                    if(sim1==0&&sim2==0){
                       return max;
                    }
                    else{
                        max=max-1;
                    }
                    

                }
                 return 1;
               

        }

       


}
