package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int zone = 1;
		double price = 0.0;

		switch (zone) {
		case 1:
			price = 2.0;
			break;
		case 2:
			price = 2.35;
			break;
		case 3:
			price = 2.85;
			break;
		case 4:
			price = 2.85;
			break;
		case 5:
			price = 3.55;
			break;
		default:
			price = 4.0;

		}
		System.out.println(price);

	}

}
