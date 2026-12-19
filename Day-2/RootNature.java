import java.util.Scanner;

public class RootNature {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a != 0) {
            int D = b * b - 4 * a * c;

            if (D > 0) {
                double r1 = (-b + Math.sqrt(D)) / (2 * a);
                double r2 = (-b - Math.sqrt(D)) / (2 * a);
                System.out.println("Discriminant: " + D + " | Nature: Two Real Roots");
                System.out.println("Roots: " + r1 + " and " + r2);
            } 
            else if (D == 0) {
                double r = -b / (2 * a);
                System.out.println("Discriminant: " + D + " | Nature: One Repeated Root");
                System.out.println("Root: " + r);
            } 
            else {
                double real = -b / (2 * a);
                double img = Math.sqrt(-D) / (2 * a);
                System.out.println("Discriminant: " + D + " | Nature: No Real Roots");
                System.out.println("Complex Roots: " + real + " + " + img + "i and " + real + " - " + img + "i");
            }
        } 
        else {
            System.out.println("Not a quadratic equation (a cannot be 0).");
        }

        sc.close();
    }}
