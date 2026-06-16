public class ProxyPatternTest {
    public static void main(String[] args) {

        Image image1 = new ProxyImage("photo1.jpg");

        // First call → loads image
        image1.display();

        System.out.println();

        // Second call → uses cached image
        image1.display();
    }
}