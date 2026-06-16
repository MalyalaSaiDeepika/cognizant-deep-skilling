public class OrderSortTest {

    public static void main(String[] args) {

        Order[] orders = {
            new Order(101, "Deepika", 5000),
            new Order(102, "Rahul", 2000),
            new Order(103, "Anu", 8000),
            new Order(104, "Vikram", 3000)
        };

        quickSort(orders, 0, orders.length - 1);

        System.out.println("Sorted Orders by Price (Quick Sort):");

        for (Order o : orders) {
            o.display();
        }
    }

    // QUICK SORT FUNCTION
    public static void quickSort(Order[] arr, int low, int high) {

        if (low < high) {

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // PARTITION FUNCTION
    public static int partition(Order[] arr, int low, int high) {

        double pivot = arr[high].totalPrice;
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j].totalPrice < pivot) {

                i++;

                Order temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Order temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}