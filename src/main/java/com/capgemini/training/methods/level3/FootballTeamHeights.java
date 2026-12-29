// Program to generate random heights (150-250 cm) for 11 football players and find sum, mean, shortest, and tallest
class FootballTeamHeights {
    // Method to generate random heights in the inclusive range [minHeight, maxHeight]
    public int[] generateRandomHeights(int teamSize, int minHeight, int maxHeight) {
        int range = maxHeight - minHeight + 1;
        int[] heights = new int[teamSize];

        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * range) + minHeight;
        }
        return heights;
    }

    // Method to calculate the sum of all heights
    public int findSum(int[] heights) {
        int sum = 0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }
        return sum;
    }

    // Method to calculate the mean height
    public double findMean(int[] heights) {
        int sum = findSum(heights);
        return (double) sum / heights.length;
    }

    // Method to find the shortest height
    public int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            shortest = Math.min(shortest, heights[i]);
        }
        return shortest;
    }

    // Method to find the tallest height
    public int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            tallest = Math.max(tallest, heights[i]);
        }
        return tallest;
    }

    public static void main(String[] args) {
        // Declare fixed variables
        int teamSize = 11;
        int minHeightCm = 150;
        int maxHeightCm = 250;

        // Generate player heights
        FootballTeamHeights teamStats = new FootballTeamHeights();
        int[] heights = teamStats.generateRandomHeights(teamSize, minHeightCm, maxHeightCm);

        // Display generated player heights
        System.out.print("Player heights (in cm): ");
        for (int i = 0; i < heights.length; i++) {
            System.out.print(heights[i] + " ");
        }
        System.out.println();

        // Compute and display sum, mean, shortest, and tallest heights
        int sum = teamStats.findSum(heights);
        double mean = teamStats.findMean(heights);
        int shortest = teamStats.findShortest(heights);
        int tallest = teamStats.findTallest(heights);

        System.out.println("Sum of heights: " + sum + " cm");
        System.out.printf("Mean height: %.2f cm%n", mean);
        System.out.println("Shortest height: " + shortest + " cm");
        System.out.println("Tallest height: " + tallest + " cm");
    }
}
