public class InventoryTest {

    public static void main(String[] args) {

        Inventory inv = new Inventory();

        // Add products
        inv.addProduct(new Product(1, "Laptop", 10, 50000));
        inv.addProduct(new Product(2, "Phone", 20, 20000));

        System.out.println("After Adding:");
        inv.displayProducts();

        // Update product
        inv.updateProduct(1, new Product(1, "Laptop", 8, 48000));

        System.out.println("\nAfter Update:");
        inv.displayProducts();

        // Delete product
        inv.deleteProduct(2);

        System.out.println("\nAfter Delete:");
        inv.displayProducts();
    }
}