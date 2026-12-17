package basic_java;

import java.util.Scanner;

public class chardatatype {
    static void main() {
        Scanner sc = new Scanner(System.in);
        char s = 'a';
        int x = s;//implicit type conversion
        System.out.println(x);
        char v = '0';
        double y = v;
        System.out.println(y);
        char d = 'Y';
        System.out.println(d-9);
    }
}
