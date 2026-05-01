package learn;

import java.util.stream.IntStream;

public class A1 {

    public static void main(String[] args) {
          // prime number or not
        System.out.println( " No is prime: " + isPrime(200));
        System.out.println(" No is prime: " + isPrime(199));
        System.out.println(" No is prime: " + isPrime(197));
        System.out.println(" No is prime: " + isPrime(189));
    }



    static boolean isPrime(int n){

        System.out.print(n);
        return !(IntStream.rangeClosed(2,n/2).anyMatch(i -> n%i==0));


/*        System.out.print(n);
        if(n<2 || n%2==0){
            return false;
        }
        boolean isPrime=true;
        for(int i=3;i*i<n;i=i+2){
           // System.out.println(i);
              if(n%i==0){
                   isPrime =false;
                   break;
              }
        }
        return isPrime;*/

    }
}
