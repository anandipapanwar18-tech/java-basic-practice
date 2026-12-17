import java.util.Scanner;
class LinkedList {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }
    Node head = null;
    void insertAtFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        System.out.println("Node inserted");
    }
    void display() {
        Node temp = head;

        if (temp == null) {
            System.out.println("List is empty");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
    void search(int data) {
        Node p = head;
        int pos = 1;

        while (p != null) {
            if (p.data == data) {
                System.out.println("Element found at position: " + pos);
                return;
            }

            p = p.next;
            pos++;
        }

        System.out.println("Element not found");
    }


    void count() {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total nodes: " + count);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();
        int choice, data;
        do {
            System.out.println("\n1. Insert at First");
            System.out.println("2. Display");
            System.out.println("3. Search");
            System.out.println("4. Count");
            System.out.println("5. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter data:");
                    data = sc.nextInt();
                    list.insertAtFirst(data);
                    break;

                case 2:
                    list.display();
                    break;

                case 3:
                    System.out.println("Enter element to search:");
                    data = sc.nextInt();
                    list.search(data);
                    break;

                case 4:
                    list.count();
                    break;

                case 5:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
