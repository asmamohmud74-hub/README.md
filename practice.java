import java.util.Scanner;

public class practice {


    public static class CircularQueue {

        int[] queue;
        int front, rear, size, capacity;

        // Constructor
        CircularQueue(int capacity) {
            this.capacity = capacity;
            queue = new int[capacity];

            front = 0;
            rear = -1;
            size = 0;
        }

        // Check if Queue is Empty
        boolean isEmpty() {
            return size == 0;
        }

        // Check if Queue is Full
        boolean isFull() {
            return size == capacity;
        }

        // Check Duplicate Value
        boolean isDuplicate(int value) {
            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;

                if (queue[index] == value) {
                    return true;
                }
            }
            return false;
        }

        // Insert (Enqueue)
        void enqueue(int value) {

            if (isFull()) {
                System.out.println("Error: Queue is Full!");
                return;
            }

            if (isDuplicate(value)) {
                System.out.println("Error: Duplicate Value Not Allowed!");
                return;
            }

            rear = (rear + 1) % capacity;
            queue[rear] = value;
            size++;

            System.out.println(value + " inserted successfully.");
        }

        // Remove (Dequeue)
        void dequeue() {

            if (isEmpty()) {
                System.out.println("Error: Queue is Empty!");
                return;
            }

            int removed = queue[front];

            front = (front + 1) % capacity;
            size--;

            if (size == 0) {
                front = 0;
                rear = -1;
            }

            System.out.println("Removed Element: " + removed);
        }

        // Display Queue
        void display() {

            if (isEmpty()) {
                System.out.println("Queue is Empty!");
                return;
            }

            System.out.print("Circular Queue: ");

            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                System.out.print(queue[index] + " ");
            }

            System.out.println();
        }

        // Search Element
        void search(int value) {

            if (isEmpty()) {
                System.out.println("Queue is Empty!");
                return;
            }

            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;

                if (queue[index] == value) {
                    System.out.println(value + " Found in Queue.");
                    return;
                }
            }

            System.out.println(value + " Not Found in Queue.");
        }

        // Main Method
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter Queue Capacity: ");
            int capacity = input.nextInt();

            while (capacity <= 0) {
                System.out.print("Capacity must be positive. Enter again: ");
                capacity = input.nextInt();
            }

            CircularQueue cq = new CircularQueue(capacity);

            int choice;

            do {
                System.out.println("\n===== CIRCULAR QUEUE MENU =====");
                System.out.println("1. Insert Element (Enqueue)");
                System.out.println("2. Delete Element (Dequeue)");
                System.out.println("3. Display Queue");
                System.out.println("4. Search Element");
                System.out.println("5. Check if Queue is Empty");
                System.out.println("6. Check if Queue is Full");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = input.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Value: ");
                        int value = input.nextInt();
                        cq.enqueue(value);
                        break;

                    case 2:
                        cq.dequeue();
                        break;

                    case 3:
                        cq.display();
                        break;

                    case 4:
                        System.out.print("Enter Value to Search: ");
                        int searchValue = input.nextInt();
                        cq.search(searchValue);
                        break;

                    case 5:
                        System.out.println(
                                cq.isEmpty() ? "Queue is Empty" : "Queue is Not Empty"
                        );
                        break;

                    case 6:
                        System.out.println(
                                cq.isFull() ? "Queue is Full" : "Queue is Not Full"
                        );
                        break;

                    case 7:
                        System.out.println("Program Exited Successfully.");
                        break;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }

            } while (choice != 7);

            input.close();
        }
    }

}
