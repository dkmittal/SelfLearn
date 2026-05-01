package learn;

import java.util.*;

public class progams {

    public static void main(String[] args) {
        // pair sum is 10 in a given array

        int[] arr = new int[] {1,3,6,7,9,4,5,8,2};
        //1,1 3,2  6,3 7,4 9,5
        int target=10;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int comp = target - arr[i]; //9,3,6,7,9,,
            if(map.containsKey(comp)){
                System.out.println(map.get(comp)+ "," + comp + " " + i + arr[i] );
            }
            map.put(arr[i],i);
        }
    }



    static void usingSet(int[] arr,int target){
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<arr.length; i++){
            int temp = target-arr[i];
            if(set.contains(temp)){
                System.out.println("pos" + i );
            }else {
                set.add(arr[i]);
            }
        }
        set.forEach(System.out::print);
    }
}
