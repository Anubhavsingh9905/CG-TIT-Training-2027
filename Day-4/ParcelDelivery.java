import java.util.Scanner;

public class ParcelDelivery {

    public static String getRatingTier(int rating) {
        if (rating >= 80) {
            return "Tier-1 Urgent";
        } else if (rating >= 40) { // Automatically handles 40 to 79
            return "Tier-2 Fast";
        } else {
            return "Tier-3 Standard";
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile: ");
        boolean Fragile = sc.next().equalsIgnoreCase("yes");

        System.out.print("Perishable: ");
        boolean Perishable = sc.next().equalsIgnoreCase("yes");

        System.out.print("Express: ");
        boolean Express = sc.next().equalsIgnoreCase("yes");

        System.out.print("Distance: ");
        int distance = sc.nextInt();

        int score = 0;

        if (Fragile) {
            score += 40;
        }

        if (Perishable) {
            score += 50;
        }

        if (Express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        System.out.print("Priority Score: " + score + " | Tier: " + getRatingTier(score));

        sc.close();
    }
}
