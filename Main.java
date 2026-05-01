package learn;

import java.util.HashSet;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //System.out.printf("Hello and welcome!");

        Stack<String> dd;

        //longest substring non retitive
        String abc = "duueieieiieeiipakuffanvbhgt";
        String pos="";
        String overalltop="";
        int val;
        HashSet<Character> hc = new HashSet<>();
        for(int i=0; i<abc.length();i++){
            char t =abc.charAt(i);
            if(hc.contains(t)){
                if(overalltop.length()<pos.length()){
                    overalltop=pos;
                    pos="";
                    hc.clear();
                }

                 if(overalltop.length()>pos.length()){

                 }
            }
               hc.add(t);
               pos+=t;
        }
           if(overalltop.length()>pos.length()){
               System.out.println("if");
               System.out.println(overalltop);
           }else{
               System.out.println("else");
               System.out.println(pos);
           }


       // char[]  ar =abc.toCharArray();




      //  int[] arr = new int[]{1,-9,3,4,5,-1,3,-2,4};

        int[] arr = new int[]{1,-9,3,4,0,0,5,-1,3,0,-2,4};

        // 0,4,0,4,5,0,5
        // 1 ,0,4,5 ,4
        //abcdefg
        //gbcdefa
        //gfcdeba
        //gfedcba
 /*       String a = "deepak prince";
            int l=0;
            int r= a.length()-1;
            String[] ff = a.split(" ");
            for (String f:ff){
                System.out.println(f);

            }*/
/*
            char[] c = a.toCharArray();
        Stream.of(c).forEach(System.out::print);
        System.out.println();
            char temp;
        for(int k=0; k<=(a.length()-1)/2;k++){
            temp = c[k];
            c[l]=c[r];
            c[r]=temp;
            l++;
            r--;
        }
        Stream.of(c).forEach(System.out::print);


         int newarr[]= new int[arr.length];
         int j=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=0){
                newarr[j]=arr[i];
                j++;
                arr[i]=arr[arr.length-1-i];
                arr[arr.length-1-i]=0;
            }
        }
        System.out.println();
      for (int i: arr){
          System.out.print(i+",");
      }



        //move -negative numbers in the begining
       // 000,111,2222
        int left=0;
        int right= arr.length-1;
        while(left<right){

            if(arr[left]==0){
                int temp1 = arr[left];
                arr[left]=arr[right];
                arr[right]=temp1;
                right--;
            }else {
                left++;
            }

        }

        for (int i : arr){
           // System.out.print(i+",");
        }
*/


    }


}