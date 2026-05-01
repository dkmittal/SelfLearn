package learn;

public class aa {

    public static void main(String[] args) {

        System.out.println( checkAnagram( "zzzzccccyyccyxxxabrrcfdggg", "zccczzzyyyxxxbrrcadgggf"));

    }

    public static Boolean  checkAnagram(String a,String b){
        // check for anagram
        //  abcfd , bcadf

        int[] count = new int[256];
        for(char c : a.toCharArray()){

            count[2]++;
            System.out.println(count[c - 'a']);
        }

        for(char c : b.toCharArray()){

            count[c - 'a']--;
            System.out.println(count[c - 'a']);
        }


/*
        if(a.length()!=b.length()){
            return false;
        }

        Map<Character,Integer> map = new HashMap<>();

        for(char c : a.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

      //  map.forEach((k,v) -> System.out.println(" "+k+" " + v));

        Map<Character,Long> m2=    a.chars().mapToObj(c -> (char) c).
              collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        //a.toCharArray()
*/



        return true;
    }

}
