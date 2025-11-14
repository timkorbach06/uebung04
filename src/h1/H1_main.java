package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int zone = 26;
		double price = 2.00;
		switch (zone) {
		case 1:
			price = 2.00;
			break;
		case 2:
			price = 2.35;
			break;
		case 3:
		case 4:
			price = 2.85;
			break;
		case 5:
			price = 3.55;
			break;
		default:
			price = 4.00;
			break;
		}
		System.out.println("Der Preis in Euro beträgt " + price);
		System.out.println("Durchfahrene Zonen: " + zone);
	}

}
