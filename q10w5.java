package bca;
import java.util.Scanner;

public class q10w5 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the number: ");
        int n = s.nextInt();
        int r;
        String hex = "";

        while (n > 0){
            r = n % 16;
            if(r >= 10){
                if(r == 10){
                    hex = "A" + hex;
                } else if (r == 11) {
                    hex = "B" + hex;
                } else if (r == 12) {
                    hex = "C" + hex;
                } else if (r == 13) {
                    hex = "D" + hex;
                } else if (r == 14) {
                    hex = "E" + hex;
                } else  {
                    hex = "F" + hex;
                }
            } else {
                hex = r + hex;   // prepend instead of append
            }
            n = n / 16;
        }

        System.out.println("Hexadecimal: " + hex);
    }
}
