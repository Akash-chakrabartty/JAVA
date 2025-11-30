import java.util.Scanner;

public class day_4_4 {
    public static void main(String[] args) {

        @SuppressWarnings("resource")
        Scanner xoxo = new Scanner(System.in) ;
            String title,id,price,description,catagory;

            System.out.println("title=");
            title=xoxo.nextLine();

            System.out.println("id =");
            id =xoxo.nextLine();

            System.out.println("price=");
            price=xoxo.nextLine();


            System.out.println("description =");
            description=xoxo.nextLine();

            System.out.println("catagory=");
            catagory=xoxo.nextLine();
            
            System.out.println("write your title="+title);
            System.out.println("write your price="+price);
            System.out.println("write your id ="+id);
            System.out.println("write your description="+description);
            System.out.println("write your ccatagory="+catagory);
     
    }
    
}
