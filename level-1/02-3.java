class DistanceConverter {
    public static void main(String[] args) {
        double distanceInKm = 10.8;
        double kmToMilesFactor = 1.6;

        double distanceInMiles = distanceInKm * kmToMilesFactor;

        System.out.println("The distance " + distanceInKm + " km in miles is " + distanceInMiles);
    }
}
