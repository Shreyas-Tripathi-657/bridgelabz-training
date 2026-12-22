import java.util.Scanner;

class HeightConverter {
    public static void main(String[] args) {
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your height in centimeters: ");
        double heightInCm = input.nextDouble();

        double totalInches = heightInCm / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + heightInCm + " while in feet is " +
                           feet + " and inches is " + remainingInches);

        input.close();
    }
}
