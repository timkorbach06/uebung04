package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean x = true,y = false,a = true,b = false,c;
		int input = 10
				;
		if (input == 10 || input == 11) {
			x = true;
		}else {
			x = false;
		}
		if (input == 11 || input == 1) {
			y = true;
		}else {
			y = false;
		}
		if (x == true && y == true) {
			a = true;
		}else {
			a = false;
		}
		if((x == true)||(x!=y)) {
			b = true;
		}else {
			b = false;
		}
		if(y == true) {
			c = false;
		}else {
			c = true;
		}
		System.out.println("y ist " + y);
		System.out.println("x ist " + x);
		System.out.println("a ist " + a);
		System.out.println("b ist " + b);
		System.out.println("c ist " + c);
		System.out.println("bei einem input von " + input);
	}

}
