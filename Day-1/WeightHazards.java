public class WeightHazards {

	public static void main(String[] args) {
		Character zone = 'E';
		int weight = 60;
		boolean hazordus = true;
		boolean priority = true;
		
		int ZBC = weight;
		
		switch (Character.toUpperCase(zone)) {
		    case 'N':
		        ZBC *= 12;
		        break;
		    case 'S':
		        ZBC *= 15;
		        break;
		    case 'E':
		        ZBC *= 18;
		        break;
		    case 'W':
		        ZBC *= 14;
		        break;
		    default:
		        System.out.println("Invalid zone: " + zone);
		}
		
		double hf = 0;
		if(weight > 50) hf = ZBC * 0.1;
		
		int hef = 0;
		if(hazordus) {
			hef = 500;
		}
		
		double pt = 0;
		if(priority) {
			pt = (ZBC + (double)hf + (double)hef)*1.25;
		}
		
		System.out.println(ZBC);
		System.out.println(hf);
		System.out.println(hef);
		System.out.println(pt);
		
	}

}
