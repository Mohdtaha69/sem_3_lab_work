package bca;
import  java.util.Scanner;
public class assignment2 {
    public static void main(String[] args) {
        System.out.println("enter the number of elements: ");
        Scanner s= new Scanner(System.in);
        int a = s.nextInt();
        int[] arr = new int [a];
        for(int i =0; i< arr.length; i++){
            System.out.println("enter the "+(i+1)+" th element: ");
            arr[i] = s.nextInt();
        }
        int sum = 0;
        double avg = 0;
        for(int i =0; i<arr.length; i++){
            sum = sum + arr[i];
        }
        avg = (double)sum/arr.length;
        System.out.println("sum is "+ sum);
        System.out.println("avg is "+ avg);
    }
}
