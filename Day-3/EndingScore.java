import java.util.Scanner;

public class EndingScore {
    
    public static void percentageAndScore(int m1, int m2, int m3){
        int percentage = (m1+m2+m3)/3;

        double score = percentage/10.0;
        System.out.print("Percentage: " + percentage + " | ");
        System.out.print("Score: " + score + " | ");

        System.out.print("Standing : ");

        if(m1 >= 50 && m2 >= 50 && m3 >= 50 && score >= 8.5){
            System.out.print("First Division with Distinction");
        }
        else if((Math.min(m1, Math.min(m2, m3)) < 40) || score < 4.0){
            System.out.print("Fail");
        }
        else if(score >= 6.0){
            System.out.print("First Division");
        }
        else System.out.print("Pass");

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        percentageAndScore(m1, m2, m3);

        sc.close();
    }
}
