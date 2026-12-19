import java.util.Scanner;

public class HotelRate {
    
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        String room = sc.nextLine();

        double nightly = 0;
        switch (room) {
            case "S":
                nightly += 2000;
                break;

            case "D":
                nightly += 4000;
                break;

            case "U":
                nightly += 7000;
                break;

            default:
                System.out.println("No room selected");
                break;
        }

        int nights = sc.nextInt();

        boolean peakSeason = sc.nextBoolean();
        boolean weekend = sc.nextBoolean();
        boolean breakFast = sc.nextBoolean();

        if(peakSeason){
            nightly += nightly * 0.25;
        }

        if(weekend){
            nightly += 500;
        }

        if(breakFast){
            nightly += 350;
        }

        System.out.println("Nightly Rate: " +  nightly);
        System.out.println(nights+"-Night Total: "+ nightly*nights);

        sc.close();
    }
}

