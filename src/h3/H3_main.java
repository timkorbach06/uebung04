package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float celsiusFloat = 14.2f, fahrenheitFloat = 99.44f;
		double celsiusDouble = 14.2, fahrenheitDouble = 87.2;
		
        fahrenheitFloat = celsiusFloat * 9f / 5f + 32f;

        fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0;

        System.out.println("FLOAT-Berechnung");
        System.out.println("Celsius:     " + celsiusFloat);
        System.out.println("Fahrenheit:  " + fahrenheitFloat);

        System.out.println("DOUBLE-Berechnung");
        System.out.println("Celsius:     " + celsiusDouble);
        System.out.println("Fahrenheit:  " + fahrenheitDouble);
	}
}
