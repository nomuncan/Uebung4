package h2;

public class H2_main {

	public static void main(String[] args) {

		boolean x = true, y = true, z = false;
		boolean a = true, b = false, c = false;
		int input = 10;

		if (input == 10 || input == 11) {
			x = true;
		} else {
			x = false;
		}

		if (input == 11 || input == 1) {
			y = true;
		} else {
			y = false;
		}

		boolean E1 = x == true;
		boolean E2 = y == true;
		boolean E3 = x != y;

		if (E1 && E2) {
			a = true;
		} else {
			a = false;
		}

		if (E1 || E3) {
			b = true;
		} else {
			b = false;
		}

		if (x == true && y == true) {
			c = false;
		} else if (x == true && y == false) {
			c = true;
		} else if (x == false && y == true) {
			c = false;
		} else if (x == false && y == false) {
			c = true;
		}
	
	}


}
