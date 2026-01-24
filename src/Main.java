import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {


        classlib l = new classlib();

            boolean ist = true ;
            int op = 0 ;
        while(ist) {

            System.out.println("WELCOME TO LIRBARY ");
            System.out.println("ENTER THE NAMEO OF BOOK YOU NEED ");
            System.out.println("enter you name and roll number ");
            System.out.println("view the list ");
            op = scan.nextInt();
            switch (op){

                case 1 ->  l.lib();
                case 2 -> ist = false ;
                case 3 -> l.rn();
                case 4 -> l.show();



            }




        }




    }
}