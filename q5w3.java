package bca;
import java.util.Scanner;
public class q5w3 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the cordinates of first point ");
        float x1 = s.nextFloat();
        float y1  = s.nextFloat();
        System.out.println("enter the cordinates of second point ");
        float x2 = s.nextFloat();
        float y2  = s.nextFloat();
        float distancesqr  =  (x2-x1 ) * (x2-x1) + (y2-y1) * (y2 - y1);
        double dis = Math.sqrt(distancesqr);
        System.out.println("the distance is "+ dis);
    }
}
