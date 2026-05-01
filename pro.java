package string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class pro {

    //Write a Java program using Stream API to count the occurrence of each character in a given string.
    // String s = "deepaka";

    public static void main(String[] args) {

        //merge two unsorted array to a single sorted array

        int[] a1 = new int[]{5,3,6,1,9};
        int[] a2 = new int[]{8,2,7,4,0};

        int a3[] = new int[a1.length+a2.length];

         //Map.entry()
        Arrays.sort(a1);
        Arrays.sort(a2);

         int[] merged =  IntStream.concat(Arrays.stream(a1), Arrays.stream(a2)).sorted().toArray();

        for (int i : merged) {
            System.out.println(i);
        }

       // Arrays.stream(a1,a2).sorted().collect



       // Arrays.stream(a1).collect()


        String s = "vmlsfdml";

/*        s.chars().mapToObj(c -> (char) c).
                collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
                forEach((a,b) -> System.out.println(a+" "+ b));*/

/*
        HashMap<Character,Integer> map = new HashMap<>();

        for(char c: s.toCharArray()){

            map.put(c,map.getOrDefault(c,0)+1);
        }
*/

       // map.forEach((k,v) -> System.out.println("key:  "+ k + " value: " + v));



       // IntStream.of(s.).mapToObj(a -> (char) c).collect();

        //Stream.of(s);

        //Stream.of(s).collect(Collectors.groupingBy(Function.identity()));


    }



}
