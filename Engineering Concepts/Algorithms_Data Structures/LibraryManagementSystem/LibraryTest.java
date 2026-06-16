import java.util.Arrays;
import java.util.Comparator;

public class LibraryTest {

    public static void main(String[] args) {

        Book[] books = {
            new Book(1, "Java Basics", "James"),
            new Book(2, "Data Structures", "Mark"),
            new Book(3, "Algorithms", "CLRS"),
            new Book(4, "Python Guide", "Guido")
        };

        System.out.println("\n--- Linear Search ---");
        linearSearch(books, "Algorithms");

        System.out.println("\n--- Binary Search ---");

        // Sort books by title before binary search
        Arrays.sort(books, Comparator.comparing(b -> b.title));

        binarySearch(books, "Algorithms");
    }

    // LINEAR SEARCH
    public static void linearSearch(Book[] books, String key) {

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(key)) {
                System.out.println("Book Found:");
                b.display();
                return;
            }
        }

        System.out.println("Book not found");
    }

    // BINARY SEARCH
    public static void binarySearch(Book[] books, String key) {

        int low = 0;
        int high = books.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int compare = books[mid].title.compareToIgnoreCase(key);

            if (compare == 0) {
                System.out.println("Book Found:");
                books[mid].display();
                return;
            }
            else if (compare < 0) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        System.out.println("Book not found");
    }
}