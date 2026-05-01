package learn;

public class Pat1 {

    public static void main(String[] args) {
          int count=0;
        for(int i=1;i<=5;i++){
            count=0;
             while (count<i){
                 System.out.print("*");
                 count++;
             }
            System.out.println("");
        }
    }


}
