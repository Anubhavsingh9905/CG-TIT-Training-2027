import java.util.Scanner;

public class ClockAngle {

	public static void main(String[] args) {
		
		System.out.print("Time : ");
		Scanner sc = new Scanner(System.in);
		
		
		String time;
		time = sc.nextLine();
		
		String parts[] = time.split(":");
		
		int hour = Integer.parseInt(parts[0]);
		int minute = Integer.parseInt(parts[1]);
		
		double hourAngle = (hour % 12) * 30 + minute * 0.5;
		double minuteAngle = minute * 6;
		
		double angle = Math.abs(hourAngle - minuteAngle);
		
		if(angle > 180) {
			angle = 360 - angle;
		}
		
		System.out.println("Smaller Hand Angle at " + time + " -> " + angle + " degrees");
		
		sc.close();
	}

}
