// import java.util.Scanner;
public class SwapUsingtemp {
    public static void main(String[] args) {
       int a=2;
       int b=3;
       int temp;
       System.out.println("before swaping a = "+a+" b = "+b );




        // temp=a;
        // a=b;
        // b=temp;
        // System.out.println("After swaping a = "+a+" b = "+b );




        a=a+b;   //5
        b=a-b;   //2
        a=a-b;
        System.out.println("After swaping a = "+a+" b = "+b );
    }
}
