import java.util.Scanner;

class KmToMilesConverter {
    public static void main(String[] args) {
        double km;
        double kmPerMile = 1.6;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        km = input.nextDouble();

        double miles = km / kmPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");

        input.close();
    }
}
