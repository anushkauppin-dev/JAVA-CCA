public class FinallyDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        try {
            System.out.println("Accessing index 5...");
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: index out of range");
        } finally {
            // runs whether or not an exception occurred
            System.out.println("Finally block always executes");
        }
        System.out.println("Program continues after try-catch-finally");
    }
}
