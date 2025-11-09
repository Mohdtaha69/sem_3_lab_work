package bca;
import java.util.Scanner;

public class q6w4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the character: ");
        char a = s.next().charAt(0);
        if(a=='a'|| a=='e'|| a=='i'||a=='o'|| a=='u'||a=='A'|| a=='E'|| a=='I'||a=='O'|| a=='U'){
            System.out.println(a+ " is a vowel");
        }
        else{
            System.out.println(a + " is a consonant");
        }
    }
}
