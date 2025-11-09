package bca;
import java.util.Scanner;
public class q4w3 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter three number: ");
        float a = s.nextFloat();
        float b = s.nextFloat();
        float c = s.nextFloat();
        float avg = (a+b+c)/3.0f;
        System.out.println("the average is "+ avg);
    }
}
