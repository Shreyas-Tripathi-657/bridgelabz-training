import java.util.Scanner;

class TemperatureConversionCtoF {
    public static void main(String[] args) {
        double scaleNumerator = 9.0;
        double scaleDenominator = 5.0;
        double fahrenheitOffset = 32.0;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * scaleNumerator / scaleDenominator) + fahrenheitOffset;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}
