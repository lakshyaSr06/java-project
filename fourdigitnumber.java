package if_Else;

import java.util.Scanner;

public class fourdigitnumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number; ");
      double r = sc.nextDouble();

        if (r%5==0 || r%3==0) System.out.println("divisible by 5 and 3 ");
        else System.out.println("not divisible by 5 and 3  ");
    }
}
