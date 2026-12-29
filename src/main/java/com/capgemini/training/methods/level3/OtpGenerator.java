// Program to generate 10 six-digit OTP numbers using Math.random() and verify all are unique
class OtpGenerator {
    // Method to generate a 6-digit OTP (100000 to 999999)
    public int generateOtp() {
        int minSixDigit = 100000;
        int range = 900000;
        return (int) (Math.random() * range) + minSixDigit;
    }

    // Method to check whether all OTP values in an array are unique
    public boolean areOtpsUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Declare fixed variable and array for 10 OTPs
        int otpCount = 10;
        int[] otps = new int[otpCount];

        // Generate 10 six-digit OTP numbers
        OtpGenerator generator = new OtpGenerator();
        for (int i = 0; i < otps.length; i++) {
            otps[i] = generator.generateOtp();
        }

        // Display all generated OTPs
        System.out.println("Generated " + otpCount + " Six-Digit OTPs:");
        for (int i = 0; i < otps.length; i++) {
            System.out.println("OTP " + (i + 1) + ": " + otps[i]);
        }

        // Validate and display uniqueness result
        boolean allUnique = generator.areOtpsUnique(otps);
        System.out.println("Are all generated OTPs unique? " + allUnique);
    }
}
