public class ThrowThrowsDemo {

    // 'throws' declares that this method may pass an exception to its caller
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            // 'throw' creates and throws an exception object
            throw new Exception("Not eligible: age must be 18 or above");
        }
        System.out.println("Eligible: age is " + age);
    }

    public static void main(String[] args) {
        try {
            checkAge(20);
            checkAge(15);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
