import java.util.Scanner;

class TriangularParkRounds {
    public static void main(String[] args) {
        int targetDistanceKm = 5;
        double metersPerKm = 1000.0;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 of the triangular park (in meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 of the triangular park (in meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 of the triangular park (in meters): ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double totalDistanceMeters = targetDistanceKm * metersPerKm;
        double totalRounds = totalDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + totalRounds +
                           " to complete " + targetDistanceKm + " km");

        input.close();
    }
}
