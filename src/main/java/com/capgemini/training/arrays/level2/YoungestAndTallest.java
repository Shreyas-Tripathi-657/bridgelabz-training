// Program to find the youngest and tallest among Amar, Akbar, and Anthony
import java.util.Scanner;

class YoungestAndTallest {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Declare fixed variables and arrays for friend names, ages, and heights
        String[] friendNames = {"Amar", "Akbar", "Anthony"};
        int minValidAge = 1;
        double minValidHeight = 0.0;
        int[] ages = new int[friendNames.length];
        double[] heights = new double[friendNames.length];

        // Take user input for age and height of each friend
        System.out.println("Enter age and height for the 3 friends:");
        for (int i = 0; i < friendNames.length; i++) {
            System.out.println("\n" + friendNames[i] + ":");

            // Take and validate age input
            System.out.print("Enter age (years): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid age input. Please enter a valid integer.");
                input.next();
                i--;
                continue;
            }
            int age = input.nextInt();
            if (age < minValidAge) {
                System.err.println("Invalid age. Age must be at least 1. Please enter again.");
                i--;
                continue;
            }

            // Take and validate height input
            System.out.print("Enter height (cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid height input. Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double height = input.nextDouble();
            if (height <= minValidHeight) {
                System.err.println("Invalid height. Height must be greater than 0. Please enter again.");
                i--;
                continue;
            }

            // Store validated values into arrays
            ages[i] = age;
            heights[i] = height;
        }

        // Initialize minimum age and maximum height using the first friend
        int youngestAge = ages[0];
        double tallestHeight = heights[0];

        // Loop through arrays to find youngest age and tallest height
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < youngestAge) {
                youngestAge = ages[i];
            }
        }
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > tallestHeight) {
                tallestHeight = heights[i];
            }
        }

        // Display the youngest friend(s)
        System.out.println("\nYoungest Friend(s) (Age: " + youngestAge + "):");
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] == youngestAge) {
                System.out.println("- " + friendNames[i]);
            }
        }

        // Display the tallest friend(s)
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
