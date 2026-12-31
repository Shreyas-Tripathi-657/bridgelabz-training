// Program to generate and handle NullPointerException
class NullPointerExceptionDemo {
    // Method that generates NullPointerException by calling a String method on null
    public static void generateException() {
        String text = null;
        int length = text.length();
        System.out.println("Length: " + length);
    }

    // Method that demonstrates handling NullPointerException using try-catch
    public static void handleException() {
        String text = null;
        try {
            int length = text.length();
            System.out.println("Length: " + length);
        } catch (NullPointerException exception) {
            System.out.println("Caught NullPointerException: Attempted to call a method on a null String reference.");
            System.out.println("Exception details: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Caught RuntimeException: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        // Step 1 (original unhandled call — uncomment to observe abrupt termination):
        // generateException();

        // Step 2 (refactored call that handles the RuntimeException gracefully):
        System.out.println("Demonstrating NullPointerException handling:");
        handleException();
        System.out.println("Program continued cleanly after handling the exception.");
    }
}
