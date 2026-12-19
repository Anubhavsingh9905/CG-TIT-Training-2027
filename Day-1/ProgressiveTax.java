import java.util.Scanner;

public class ProgressiveTax {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        double income = sc.nextInt();
        double tax = 0;

        // First slab: 0 - 3 lakh (0%)
        if (income > 300000) {
            tax += Math.min(income - 300000, 400000) * 0.05;
        }

        // Second slab: 3 lakh - 7 lakh (5%)
        if (income > 700000) {
            tax += Math.min(income - 700000, 500000) * 0.10;
        }

        // Third slab: 7 lakh - 12 lakh (10%)
        if (income > 1200000) {
            tax += (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;

        System.out.println("Base Tax : Rs" + tax);
        System.out.println("Cess (4%): Rs" + cess);
        System.out.println("Total Tax: Rs"+ totalTax);
        System.out.println("Net Take-Home: Rs"+ netIncome);

        sc.close();
	}

}
