
import java.util.Scanner;

class Set {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p1 = sc.nextInt();
        int p2 = sc.nextInt();
        int p3 = sc.nextInt();
        int q = sc.nextInt();
        int e = sc.nextInt();
        int r = sc.nextInt();

        // Employees who solved only one problem
        int onlyOne = (e - r - p1 - p2 - p3 + 2 * q) / 3;

        // Employees who solved the first problem
        int first = onlyOne + p1 + p3 - q;

        System.out.println(first);
        System.out.println(onlyOne * 3);

        sc.close();
    }
}
