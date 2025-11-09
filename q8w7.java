package bca;
import java.util.Scanner;
import java.util.Arrays;
public class q8w7 {
    public static char[] sort(String s){
        char[] arr= s.toCharArray();
        for(int i =0 ;i<s.length(); i++){
           for(int j = 0; j<s.length()-1-i; j++){
               if(arr[j+1]<arr[j]){
                   char temp = arr[j];
                   arr[j] =arr[j+1];
                   arr[j+1] = temp;
               }
           }
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str1 = s.nextLine();
        String str2 = s.nextLine();
//        int n1 = str1.length();
//        int n2 = str2.length();
        char [ ]c = sort(str1);
        char [] d = sort(str2);

        if(Arrays.equals(c,d)){
            System.out.println("yes it is an anagrams");
        }
        else{
            System.out.println("no it is NOT anagram");
        }
    }
}


