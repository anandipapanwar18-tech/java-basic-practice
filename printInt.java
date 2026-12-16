import java.util.Scanner;
// class printInt{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter the integere = ");
//         int n =sc.nextInt();
//         System.out.println(n);
//     }
// }


class printInt{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[20];
        System.out.print("Enter the integere = ");
        for (int i = 0; i < 10; i++) {
            arr[i]=sc.nextInt();

        }
        System.out.println("integers entered by user");
        for (int i = 0; i < 10; i++) {
            System.out.println(arr[i]);

        }

    }
}
