import java.util.Scanner;

public class TrainArrival {
    
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter depature time: ");
        String departure = sc.next(); 

        System.out.print("Enter duration in minutes: ");
        int duration = sc.nextInt();

        String[] parts = departure.split(":");
        int depHour = Integer.parseInt(parts[0]);
        int depMinute = Integer.parseInt(parts[1]);

        
        int totalMinutes = (depHour * 60 + depMinute) + duration;

        
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        
        int arrHour = remainingMinutes / 60;
        int arrMinute = remainingMinutes % 60;

        
        String dayOrdays = (daysAhead == 1) ? "day" : "days";

        String arrhrs =  Integer.toString(arrHour);
        if(arrHour < 10) arrhrs =  "0" +  Integer.toString(arrHour);

        String arrmin =  Integer.toString(arrMinute);
        if(arrMinute < 10) arrmin =  "0" +  Integer.toString(arrMinute);


        System.out.print("Arrival Time: " + arrhrs + ":" + arrmin + " ( +" + daysAhead + " " + dayOrdays + " )");
        
        sc.close();
    }
}
