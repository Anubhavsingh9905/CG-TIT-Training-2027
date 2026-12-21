import java.util.Scanner;

public class EnergyModeSelector{

    static String modeSelector(Character season, int tempC){
        

        switch(season){
            case 'S':
                if (tempC > 28) {
                    return "High Cool";
                } else if (tempC >= 23) {
                    return "Eco Cool";
                } else {
                    return "Fan Only";
                }
            case 'W':
                if (tempC < 16) {
                    return "High Heat";
                } else if (tempC <= 22) {
                    return "Eco Heat";
                } else {
                    return "Fan Only";
                }
        }

        return " ";
    }

    static String seasonSelector(Character season){
        if(season == 'S'){
            return ("Season: Summer");
        }
        else if(season == 'W'){
            return ("Season: Winter");
        }

        return " ";
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        Character season = sc.nextLine().charAt(0);
        
        int temp = sc.nextInt();

        
        System.out.print(seasonSelector(season));
        System.out.print("Temp: "+ temp+ "C -> Mode: "+modeSelector(season, temp));



        sc.close();
    }
}