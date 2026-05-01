package string;

public class J21 {

    record Point(int x, int y) {}
    record Rectangle(Point topLeft, Point bottomRight) {}

    public static void main(String[] args) {
/*        String path = "user/bin/java";
        String[] parts = path.splitWithDelimiters("/", 0);
        for (String part : parts) {
            System.out.print(part +" ");
        }*/

        // Example of what 'obj' could be:
        Object obj = new Rectangle(new Point(10, 20), new Point(30, 40));

        if (obj instanceof Rectangle(Point x, Point x2)) {
            System.out.println("Top-left X is: " + x.x());
        }

    }
}
