package bca;
import java.util.Scanner;
public class q4w7 {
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
       if(rev.equals(str)){
           System.out.println("yes its a palindrome");
       }
       else{
           System.out.println("no its NOT a palindrome");
       }
    }
}
