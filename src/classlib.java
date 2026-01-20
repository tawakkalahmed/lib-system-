import java.util.ArrayList;
import java.util.Scanner;

public class classlib {

static ArrayList<String> t = new ArrayList<>() ;
    static ArrayList<String> name  = new ArrayList<>() ;
static Scanner scan = new Scanner(System.in);



public void lib() {

    System.out.println("book name please ");
    String book = scan.nextLine();
    char c = 0;
    for (int i = 0; i < book.length(); i++) {
        c = book.charAt(i);
    }


    if (Character.isLetter(c)) {
        if (Character.isLetterOrDigit(c)) {
            t.add(book);
            System.out.println("nice choice ");

        }

    } else {
        System.out.println("no sy or number in the start  ");
    }

}

    public void member(){

        System.out.println("eneter your name ");
        String student  = scan.nextLine();
        char c = 0;
        for (int i = 0; i < student.length(); i++) {
            c = student.charAt(i);
        }


        if (Character.isLetter(c)) {
            if (Character.isLetterOrDigit(c)) {
                name.add(student);
                System.out.println("nice choice ");

            }

        } else {
            System.out.println("no sy or number in the start  ");
        }


    }

    public void roll(){
        System.out.println("eneter you rool number ");

        int r = scan.nextInt();



    }



}







