class EarthVolumeCalculator {
    public static void main(String[] args) {
        double radiusInKm = 6378.0;
        double pi = Math.PI;
        double sphereFactorNumerator = 4.0;
        double sphereFactorDenominator = 3.0;
        double kmPerMile = 1.6;

        double volumeFactor = (sphereFactorNumerator / sphereFactorDenominator) * pi;
        double radiusInMiles = radiusInKm / kmPerMile;
        double volumeInKm3 = volumeFactor * radiusInKm * radiusInKm * radiusInKm;
        double volumeInMiles3 = volumeFactor * radiusInMiles * radiusInMiles * radiusInMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeInKm3 +
                           " and cubic miles is " + volumeInMiles3);
    }
}
