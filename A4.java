package learn;

public class A4 {

    public static void main(String[] args) {
        //Print all prime numbers between 1 and 100.

        for (int i=3;i<100;i=i+2){
            if(prime(i)){
                System.out.print(i);
            }
        }
    }

      static boolean prime(int n){

          for(int i=3;i*i<=n;i=i+2){
              if(n%i==0){
                  return false;
              }
          }
          return true;
      }


}
