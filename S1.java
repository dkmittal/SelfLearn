package string;

import java.util.stream.Collectors;

public class S1 {

    public static void main(String[] args) {
        String s1 = "avbnhj";
        String s2 = "vabnjh";

        s1.chars().sorted().mapToObj(String::valueOf).collect(Collectors.joining());

    }
}