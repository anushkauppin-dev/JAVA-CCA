public class ArrayIndexDemo {
    public static void main(String[] args) {
        ArrayExample obj = new ArrayExample();
        obj.display();
    }
}

class ArrayExample {
    void display() {
        int[] scores = {80, 90, 85};
        try {
            System.out.println(scores[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of range");
        }
    }
}
