package bca;
import java.util.Scanner;
public class q3w4 {
    public static void main(String[] args) {
        Scanner s  = new Scanner(System.in);
        System.out.println("enter the number: ");
        int a = s.nextInt();
        for(int i = 1; i<=10; i++){
            System.out.println(a + " X "+ i + " = "+ a*i);
        }
    }
}
