// Program to generate five 4-digit random numbers and find their average, minimum, and maximum
class RandomNumbersStats {
    // Method to generate an array of 4-digit random integers (1000 to 9999)
    public int[] generate4DigitRandomArray(int size) {
        int minFourDigit = 1000;
        int range = 9000;
        int[] randomNumbers = new int[size];

        for (int i = 0; i < randomNumbers.length; i++) {
            randomNumbers[i] = (int) (Math.random() * range) + minFourDigit;
        }
        return randomNumbers;
    }

    // Method to find and return {average, min, max} of an integer array
    public double[] findAverageMinMax(int[] numbers) {
        double sum = 0.0;
        int minValue = numbers[0];
        int maxValue = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
            minValue = Math.min(minValue, numbers[i]);
            maxValue = Math.max(maxValue, numbers[i]);
        }

        double average = sum / numbers.length;
        return new double[]{average, minValue, maxValue};
    }

    public static void main(String[] args) {
        // Declare fixed variables
        int arraySize = 5;
        int averageIndex = 0;
        int minIndex = 1;
        int maxIndex = 2;

        // Generate 4-digit random numbers
        RandomNumbersStats statsCalculator = new RandomNumbersStats();
        int[] randomNumbers = statsCalculator.generate4DigitRandomArray(arraySize);

        // Display generated random numbers
        System.out.print("Generated 4-digit random numbers: ");
        for (int i = 0; i < randomNumbers.length; i++) {
            System.out.print(randomNumbers[i] + " ");
        }
        System.out.println();

        // Calculate and display average, minimum, and maximum
        double[] stats = statsCalculator.findAverageMinMax(randomNumbers);
        System.out.printf("Average value: %.2f%n", stats[averageIndex]);
        System.out.printf("Minimum value: %.0f%n", stats[minIndex]);
        System.out.printf("Maximum value: %.0f%n", stats[maxIndex]);
    }
}
