// Program to find the youngest and tallest among Amar, Akbar, and Anthony using methods
import java.util.Scanner;

class YoungestAndTallestFriends {
    // Method to find the youngest age in the ages array
    public int findYoungestAge(int[] ages) {
        int youngestAge = ages[0];
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < youngestAge) {
                youngestAge = ages[i];
            }
        }
        return youngestAge;
    }

    // Method to find the tallest height in the heights array
    public double findTallestHeight(double[] heights) {
        double tallestHeight = heights[0];
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > tallestHeight) {
                tallestHeight = heights[i];
            }
        }
        return tallestHeight;
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare arrays for names, ages, and heights
        String[] friendNames = {"Amar", "Akbar", "Anthony"};
        int minValidAge = 1;
        double minValidHeight = 0.0;
        int[] ages = new int[friendNames.length];
        double[] heights = new double[friendNames.length];

        // Take and validate age and height for each friend
        System.out.println("Enter age and height for the 3 friends:");
        for (int i = 0; i < friendNames.length; i++) {
            System.out.println("\n" + friendNames[i] + ":");

            // Validate age
            System.out.print("Enter age (years): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid age input. Please enter an integer.");
                input.next();
                i--;
                continue;
            }
            int age = input.nextInt();
            if (age < minValidAge) {
                System.err.println("Invalid age. Age must be at least 1.");
                i--;
                continue;
            }

            // Validate height
            System.out.print("Enter height (cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double height = input.nextDouble();
            if (height <= minValidHeight) {
                System.err.println("Invalid height. Height must be greater than 0.");
                i--;
                continue;
            }

            ages[i] = age;
            heights[i] = height;
        }

        // Compute youngest age and tallest height using methods
        YoungestAndTallestFriends finder = new YoungestAndTallestFriends();
        int youngestAge = finder.findYoungestAge(ages);
        double tallestHeight = finder.findTallestHeight(heights);

        // Display youngest friend(s) (handles ties)
        System.out.println("\nYoungest Friend(s) (Age: " + youngestAge + "):");
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] == youngestAge) {
                System.out.println("- " + friendNames[i]);
            }
        }

        // Display tallest friend(s) (handles ties)
        System.out.printf("%nTallest Friend(s) (Height: %.2f cm):%n", tallestHeight);
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] == tallestHeight) {
                System.out.println("- " + friendNames[i]);
            }
        }

        // Close the Scanner Object
        input.close();
    }
}
