package bca;
import java.util.Scanner;
public class q6w3 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value of a: ");
        int a = s.nextInt();
        System.out.println("enter the value of b");
        int b = s.nextInt();
        System.out.println("the value of a and b before swapping is: "+ a+" "+ b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("the value of a and b after swapping is: "+ a+" "+ b);
    }

}
