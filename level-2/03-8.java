import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {
        int minutesPerHour = 60;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (in miles): ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (in miles): ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter travel hours from " + fromCity + " to " + viaCity + ": ");
        int hoursFromToVia = input.nextInt();

        System.out.print("Enter remaining travel minutes from " + fromCity + " to " + viaCity + ": ");
        int minsFromToVia = input.nextInt();

        System.out.print("Enter travel hours from " + viaCity + " to " + toCity + ": ");
        int hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter remaining travel minutes from " + viaCity + " to " + toCity + ": ");
        int minsViaToFinalCity = input.nextInt();

        int timeFromToVia = hoursFromToVia * minutesPerHour + minsFromToVia;
        int timeViaToFinalCity = hoursViaToFinalCity * minutesPerHour + minsViaToFinalCity;

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " +
                           fromCity + " to " + toCity + " via " + viaCity +
                           " is " + totalDistance + " miles and the Total Time taken is " +
                           totalTime + " minutes");

        input.close();
    }
}
