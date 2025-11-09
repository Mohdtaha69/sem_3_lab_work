package bca;
import java.util.Scanner;
public class q7w3 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the length and breadth:");
        float len = s.nextFloat();
        float breadth = s.nextFloat();
        float area = breadth* len;
        System.out.println("the area is "+ area);
    }
}
