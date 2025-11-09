package bca;
import java.util.Scanner;
public class q3w7 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter a string: ");
        String str = s.nextLine();
        String rev ="";
        int n = str.length();
        for(int i =0; i<n; i++){
            char c = str.charAt(i);
            rev =  c + rev;
        }
        System.out.println(rev);
    }
}
