
import java.util.Scanner;

public class DateRollOver {
	
	public static boolean isLeap(int year) {
		if(year % 4 == 0 && year % 100 != 0) return true;
		
		return false;
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String wholeDate = sc.nextLine();
		
		String parts[] = wholeDate.split("-");
		
		int date = Integer.parseInt(parts[0]);
		int month = Integer.parseInt(parts[1]);
		int year = Integer.parseInt(parts[2]);
		
		int dateLimit;
		if(month == 2 && isLeap(year)) {
			dateLimit = 29;
		}
		else if(month == 2 && !isLeap(year)) {
			dateLimit = 28;
		}
		else if(month == 1 || month == 3 || month == 5 || month == 7 || month == 8 
				|| month == 10 || month == 12) {
			
			dateLimit = 31;
		}
		else dateLimit = 30;
		
		int monthLimit = 12;
		
		int outputDate, outputMonth, outputYear = year;
		if(date + 1 > dateLimit) {
			outputDate = 1;
			outputMonth = month + 1;
		}
		else {
			outputDate = date + 1;
			outputMonth = month;
		}
		
		if(month + 1 > monthLimit) {
			outputMonth = 1;
			outputYear = year + 1;
		}
		
		
		System.out.println(outputDate + "-" + outputMonth + "-" + outputYear);

		sc.close();
	}

}
