
import java.util.Scanner;


public class AcessChecker {

    static String checker(int code){
        String s;

        s = " View: " + ((code & 1) == 1 ? "Yes" : "No");

        s += " Edit: " + ((code & 2) == 1 ? "Yes" : "No");

        s += " Delete: " + ((code & 5) == 1 ? "Yes" : "No");

        return s;
    } 

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        if(code <= 0 || code > 7){
            System.out.print("Invalid Argument");
        }
        else {
            System.out.print("Code " + code + " -> " + checker(code));
        }
        sc.close();
    }
}
