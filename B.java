package learn;

class  A {


}
public class B extends A {

    void display(){
        System.out.println("vv");
    }

    public static void main(String[] args) {
        A a = new B();
       // System.out.println(a.display());
    }
}
