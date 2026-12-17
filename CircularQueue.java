
import java.util.Scanner;

public class CircularQueue {

    static int[] arr = new int[5];
    static int front = -1;
    static int rear = -1;
    static int size = 5;

    // Check Full
    static void isFull() {
        if ((rear + 1) % size == front) {
            System.out.println("Queue is Full");
        } else {
            System.out.println("Queue is not Full");
        }
    }

    // Check Empty
    static void isEmpty() {
        if (front == -1) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Queue is not Empty");
        }
    }

    // Insert element
    static void enqueue(int data) {
        if ((rear + 1) % size == front) {
            System.out.println("Queue is Full");
        } else {
            if (front == -1) {
                front = 0;
            }

            rear = (rear + 1) % size;
            arr[rear] = data;

            System.out.println(data + " inserted");
        }
    }

    // Delete element
    static void dequeue() {
        if (front == -1) {
            System.out.println("Queue is Empty");
        } else {
            int z = arr[front];
            System.out.println("Deleted: " + z);

            if (front == rear) {
                front = rear = -1;
            } else {
                front = (front + 1) % size;
            }
        }
    }

    // Peek
    static void peek() {
        if (front == -1) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front element: " + arr[front]);
        }
    }

    // Display
    static void display() {
        if (front == -1) {
            System.out.println("Queue is Empty");
        } else {
            int i = front;

            while (true) {
                System.out.print(arr[i] + " ");

                if (i == rear) {
                    break;
                }

                i = (i + 1) % size;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. IsFull");
            System.out.println("5. IsEmpty");
            System.out.println("6. Display");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element: ");
                    int data = sc.nextInt();
                    enqueue(data);
                    break;

                case 2:
                    dequeue();
                    break;

                case 3:
                    peek();
                    break;

                case 4:
                    isFull();
                    break;

                case 5:
                    isEmpty();
                    break;

                case 6:
                    display();
                    break;

                case 7:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}
