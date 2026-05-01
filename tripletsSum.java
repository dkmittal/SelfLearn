package learn;

import java.util.HashMap;
import java.util.Map;

public class tripletsSum {

    public static void main(String[] args) {

        //Find the Triplets: Find all unique sets of three numbers in an array that sum up to exactly zero (the 3Sum problem).

        // 1,2,-3,4,5,-9,0,4,-4
        // 1  2

        int[] arr = new int[] {1,2,-3,4,5,-9,0,4,-4};

        Map<Integer,Integer> map= new HashMap<>();


        int target =0;
        for(int i=0;i<arr.length;i++){

            int num = arr[i]+arr[i+1]-target;
                  map.put(arr[i],i);
        }

    }
}
