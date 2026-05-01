package learn;

class ab {

}

public class equ {

    public static boolean isVlaid(Boolean value){
        final int j=0;
       // j=1;
        String s;
        if(!value.equals(Boolean.FALSE)){
            return true ;
        }else{
            return false;}
}
    public static void main(String[] args) {
        System.out.println(isVlaid(Boolean.FALSE));

     //   int[] eqmArr = { -7, 1, 5, 2, -4, 3, 0 };

        int[] eqmArr = { -7, 4, 5, 2, -4, 3, 2 };

        //total elements 7
        //-7                             0
   // 1    //-7+1 =-6                     //0+3 = 3 = -6 winner
   // 2    //-6+5 = -1                    //0+3 = 3 = 3 winner
   // 3   //-6+5 = -1                    //3+-4 = -1 .. equal case no winner tie increse ++
        //if no winner equal case check for remaining item, if remaining item is 1 exit

        //-6  0  -6-5=-1,   3 ... -1
        //  2 4 6  1 9 3  // 0    6    ...6     7 ...1 5   2 4
        // -6 3 .. -6  0   .. -1  3 ..// 0   6  1 6 1 5  2 4
        int left=0;int right = eqmArr.length-1;
        int len = eqmArr.length-1;  // -7     0
        int leftSum=eqmArr[0];int rightSum=eqmArr[len];
        int item=1;
        while(left<right){
            System.out.println("item : "+ item);
            if(Math.abs(leftSum+eqmArr[left+1]) > Math.abs(rightSum+eqmArr[right-1])  ){
                left++; leftSum=leftSum+eqmArr[left];
            }else if(Math.abs(leftSum+eqmArr[left+1]) < Math.abs(rightSum+eqmArr[right-1])) {
                right--; rightSum=rightSum+eqmArr[right];
            }else{
                left++; right--;
                leftSum=leftSum+eqmArr[left];
                rightSum=rightSum+eqmArr[right];
                if(right-left==2){
                    System.out.println("eq element and index : "+ (left+1) + " "+ eqmArr[left+1] );
                    break;
                }
            }
            item++;
        }



      /*  System.out.println("equb: " + eq);
        System.out.println("left: " + left);
        System.out.println("right: "+ right);
        System.out.print("left arr : ");
      for(int i=0;i<left;i++){
          System.out.print(eqmArr[i]+ ",");
      }
        System.out.print("right arr : ");
        for (int i=right;i<=len;i++){
            System.out.print(eqmArr[i]+ ",");
        }*/


    }
}
