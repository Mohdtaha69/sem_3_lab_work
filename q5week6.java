package bca;

public class q5week6 {
    public static boolean isprime(int a){
        boolean prime = true;
        if(a<=1){
            prime = false;
        }
        else{
            for(int i =2 ; i<a; i++){
                if(a%i==0){
                    prime = false;

                }
            }
        }
        return prime;
    }
    public static void main(String[] args) {
        for(int i =1; i<=100; i++){
            if(isprime(i)){
                System.out.print(i+" ");
        };
    }
}
}
