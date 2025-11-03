import java.util.*;

// Class representing a Customer Order
class Order {
    int orderId;
    long timestamp; // using long for large timestamps

    public Order(int orderId, long timestamp) {
        this.orderId = orderId;
        this.timestamp = timestamp;
    }
}

public class MergeSortOrders {

    // Merge Sort function
    public static void mergeSort(Order[] orders, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            // Sort the left and right halves
            mergeSort(orders, left, mid);
            mergeSort(orders, mid + 1, right);

            // Merge the sorted halves
            merge(orders, left, mid, right);
        }
    }

    // Function to merge two halves
    public static void merge(Order[] orders, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Order[] leftArr = new Order[n1];
        Order[] rightArr = new Order[n2];

        // Copy data to temp arrays
        for (int i = 0; i < n1; i++)
            leftArr[i] = orders[left + i];
        for (int j = 0; j < n2; j++)
            rightArr[j] = orders[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Merge the temp arrays back into the main array
        while (i < n1 && j < n2) {
            if (leftArr[i].timestamp <= rightArr[j].timestamp) {
                orders[k] = leftArr[i];
                i++;
            } else {
                orders[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements of leftArr, if any
        while (i < n1) {
            orders[k] = leftArr[i];
            i++;
            k++;
        }

        // Copy remaining elements of rightArr, if any
        while (j < n2) {
            orders[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // Main function
    public static void main(String[] args) {
        // Example: create random orders
        int n = 10; // change to 1_000_000 for large dataset
        Order[] orders = new Order[n];
        Random rand = new Random();

        // Generate random orders with random timestamps
        for (int i = 0; i < n; i++) {
            orders[i] = new Order(i + 1, rand.nextInt(10000));
        }

        System.out.println("Before Sorting:");
        for (Order o : orders) {
            System.out.println("Order ID: " + o.orderId + " | Timestamp: " + o.timestamp);
        }

        // Sort orders by timestamp
        mergeSort(orders, 0, orders.length - 1);

        System.out.println("\nAfter Sorting:");
        for (Order o : orders) {
            System.out.println("Order ID: " + o.orderId + " | Timestamp: " + o.timestamp);
        }
    }
}
