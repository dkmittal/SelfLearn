package learn;

public class A2 {

    public static void main(String[] args) {

       //reverse a string

        System.out.println( "reverse of deepak : " + reverseString("deepak") );
        System.out.println( "reverse of  diwali : " + reverseString("diwali") );
        System.out.println( "reverse of kepeing : " + reverseString("kepeing") );
    }

    static String reverseString(String s){
          StringBuilder r = new StringBuilder();
         for(int i=s.length()-1;i>=0;i--){
             r.append(s.charAt(i));
         }



        return r.toString();
    }

}
