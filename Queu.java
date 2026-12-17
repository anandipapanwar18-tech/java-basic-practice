
import java.util.Scanner;

public class Queu {

    static int[] arr = new int[5];
    static int front = -1;
    static int rear = -1;

    static void isFull() {
        if (rear == 4) {
            System.out.println("Queue is Full");
        } else {
            System.out.println("Queue is not Full");
        }
    }

    static void isEmpty() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Queue is not Empty");
        }
    }

    static void enqueue(int data) {
        if (rear == 4) {
            System.out.println("Queue is Full");
        } else {
            if (front == -1) {
                front = 0;
            }
            rear++;
            arr[rear] = data;
            System.out.println(data + " inserted");
        }
    }

    static void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            int z = arr[front];
            System.out.println("Deleted: " + z);
            front++;
        }
    }

    static void peek() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front element: " + arr[front]);
        }
    }

    static void display() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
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

            System.out.print("Enter your choice: ");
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
