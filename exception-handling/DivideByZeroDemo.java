public class DivideByZeroDemo {
    public static void main(String[] args) {
        Dividebyzero obj = new Dividebyzero();
        obj.division(15);
    }
}

class Dividebyzero {
    void division(int n) {
        try {
            int q = n / 0;
        } catch (ArithmeticException e) {
            System.out.print("Cannot divide by 0");
        }
    }
}
