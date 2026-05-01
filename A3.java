package learn;

public class A3 {

    public static void main(String[] args) {

        System.out.println( frdbrd("aba"));
        System.out.println( frdbrd("abba"));
        System.out.println( frdbrd("abc"));
    }

    //abba ... l=4 ..1=3 .. 2          0 1 2 3 ..
     static boolean frdbrd(String s){
         s=s.toLowerCase();
         for (int left = 0, right = s.length() - 1; left < right; left++, right--) {
             if (s.charAt(left) != s.charAt(right)) {
                 return false;
             }
         }
         return true;
    }
}
