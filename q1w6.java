package bca;
import java.util.Scanner;

import static java.lang.Math.*;

public class q1w6 {
    public static void main(String[] args) {
       double n=5;
       double a=2;

       int i;
       double sum=0;
       for( i=0;i<=n;i++){
           if(i%2==0){
             sum+=1/ Math.exp(a,i);


           }
           else{
               sum-=1/ exp(a,i);

           }
       } System.out.println(sum);
            }
        }


