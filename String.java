import java.util.Scanner;
public class String {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String str=sc.next();
        System.out.println("Enter the charachter");
        char c=sc.next().charAt(0);

        int count=0;
        for(int i=0;i<str.length(); i++){
            if(str.CharAt(i)==c)
                count++;
        }
    System.out.println(count);        

    }
}
   