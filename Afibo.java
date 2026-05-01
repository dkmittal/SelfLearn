package learn;

public class Afibo {

    public static void main(String[] dd){

        System.out.println(" fibo is : " + fibo(5) );
    }
     //1 1 2 3 5 8 13

     static int fibo(int n){
           if(n<2)
               return n;
        return fibo(n-1) + fibo(n-2);
     }

    static int fact(int n){
        if(n<=1)
        {return 1;};
        return n*fibo(n-1);
    }
}
