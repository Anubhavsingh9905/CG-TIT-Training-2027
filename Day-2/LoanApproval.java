import java.util.Scanner;

public class LoanApproval{

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int creditScore;
        System.out.print("Enter credit score");
        creditScore = sc.nextInt();

        int income;
        System.out.print("Enter Annual Income");
        income = sc.nextInt();

        int debtRatio;
        System.out.print("Enter Debt Ratio");
        debtRatio = sc.nextInt();

        if(creditScore < 600){
            System.out.println("Loan Decision: Rejected");
        }
        else if(creditScore >= 750 && debtRatio <= 40){
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }
        else if(income >= 400000 && debtRatio <= 35){
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else{
            System.out.println("Manual Review");
        }


        sc.close();
    }
}