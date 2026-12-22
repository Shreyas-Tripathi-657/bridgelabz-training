import java.util.Scanner;

class TemperatureConversionFtoC {
    public static void main(String[] args) {
        double scaleNumerator = 5.0;
        double scaleDenominator = 9.0;
        double fahrenheitOffset = 32.0;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - fahrenheitOffset) * scaleNumerator / scaleDenominator;

        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

        input.close();
    }
}
