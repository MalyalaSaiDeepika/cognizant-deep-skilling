import java.util.HashMap;

public class Inventory {

    HashMap<Integer, Product> products = new HashMap<>();

    // ADD product
    public void addProduct(Product p) {
        products.put(p.productId, p);
    }

    // UPDATE product
    public void updateProduct(int id, Product newProduct) {
        products.put(id, newProduct);
    }

    // DELETE product
    public void deleteProduct(int id) {
        products.remove(id);
    }

    // DISPLAY all
    public void displayProducts() {
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }
}