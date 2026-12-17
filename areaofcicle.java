package basic_java;

import java.util.Scanner;

public class areaofcicle {
    static void main() {
        //calculate volume of sphere 4/3*pi*r*r*r
        Scanner sr = new Scanner(System.in);
        System.out.print("enter the value: ");
        double l = sr.nextInt();
        System.out.print("enter the value: ");
        double b = sr.nextInt();
        System.out.print("enter the value: ");
        double h = sr.nextInt();
        System.out.print("your answer is : ");
        double tsa = 2*(l*b+b*h+l*h);
        System.out.println(tsa);

    }
    //kota patna expree
}
