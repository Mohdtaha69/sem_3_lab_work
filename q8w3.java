package bca;
import java.util.Scanner;
public class q8w3 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the celsius");
        double cel = s.nextDouble();
        double fahrenheit  = (cel* 9/5) + 32;
        System.out.println(fahrenheit);
    }
}
