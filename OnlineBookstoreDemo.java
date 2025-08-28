import java.util.*;
import javax.swing.*;

// Class đại diện cho một đơn hàng
class Order {
    int orderId;
    String customerName;
    String shippingAddress;
    List<String> books;

    public Order(int orderId, String customerName, String shippingAddress, List<String> books) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.books = books;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
                ", Customer: " + customerName +
                ", Address: " + shippingAddress +
                ", Books: " + books;
    }
}

// Queue ADT Implementation (FIFO)
class QueueADT<T> {
    private final LinkedList<T> queue = new LinkedList<>();

    public void enqueue(T item) {
        queue.addLast(item);
    }

    public T dequeue() {
        if (queue.isEmpty()) return null;
        return queue.removeFirst();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Stack ADT Implementation (LIFO)
class StackADT<T> {
    private final LinkedList<T> stack = new LinkedList<>();

    public void push(T item) {
        stack.addFirst(item);
    }

    public T pop() {
        if (stack.isEmpty()) return null;
        return stack.removeFirst();
    }

    public T peek() {
        if (stack.isEmpty()) return null;
        return stack.getFirst();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}

// Sorting Algorithms
class SortingAlgorithms {
    // Insertion Sort
    public static void insertionSort(List<String> list) {
        for (int i = 1; i < list.size(); i++) {
            String key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j).compareTo(key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // QuickSort
    public static void quickSort(List<String> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(List<String> list, int low, int high) {
        String pivot = list.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).compareTo(pivot) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }
}

// Searching Algorithms
class SearchingAlgorithms {
    // Linear Search
    public static Order linearSearch(List<Order> orders, int orderId) {
        for (Order order : orders) {
            if (order.orderId == orderId) {
                return order;
            }
        }
        return null;
    }

    // Binary Search (danh sách phải được sắp xếp trước)
    public static Order binarySearch(List<Order> orders, int orderId) {
        int low = 0, high = orders.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (orders.get(mid).orderId == orderId) {
                return orders.get(mid);
            } else if (orders.get(mid).orderId < orderId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
}

// Main Class Demo (dùng GUI thay cho terminal)
public class OnlineBookstoreDemo {
    public static void main(String[] args) {
        StringBuilder output = new StringBuilder();

        // Tạo một vài đơn hàng
        Order order1 = new Order(101, "Alice", "Hanoi",
                new ArrayList<>(Arrays.asList("Java", "Python", "C++")));
        Order order2 = new Order(102, "Bob", "Saigon",
                new ArrayList<>(Arrays.asList("HTML", "CSS", "JavaScript")));
        Order order3 = new Order(103, "Charlie", "Danang",
                new ArrayList<>(Arrays.asList("AI", "ML", "DL")));

        // Queue demo (FIFO)
        QueueADT<Order> orderQueue = new QueueADT<>();
        orderQueue.enqueue(order1);
        orderQueue.enqueue(order2);
        orderQueue.enqueue(order3);

        output.append("Processing Orders in Queue:\n");
        while (!orderQueue.isEmpty()) {
            Order current = orderQueue.dequeue();
            output.append(current).append("\n");
            // Sort books in order
            SortingAlgorithms.insertionSort(current.books);
            output.append("Sorted Books: ").append(current.books).append("\n\n");
        }

        // Stack demo (Undo)
        StackADT<String> actions = new StackADT<>();
        actions.push("Add Book");
        actions.push("Update Address");
        actions.push("Cancel Order");
        output.append("Undo last action: ").append(actions.pop()).append("\n\n");

        // Searching demo
        List<Order> orderList = Arrays.asList(order1, order2, order3);
        Order foundOrder = SearchingAlgorithms.linearSearch(orderList, 102);
        output.append("Linear Search Result: ").append(foundOrder).append("\n");

        orderList.sort(Comparator.comparingInt(o -> o.orderId));
        Order binaryFound = SearchingAlgorithms.binarySearch(orderList, 103);
        output.append("Binary Search Result: ").append(binaryFound).append("\n");

        // Hiển thị kết quả ra GUI thay vì terminal
        JOptionPane.showMessageDialog(null, output.toString(), "Online Bookstore", JOptionPane.INFORMATION_MESSAGE);
    }
}
