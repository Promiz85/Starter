package Javaexercise;

import java.util.Scanner;

public class bao {
    public static void main(String[] args) {
           int x;
           int y;
           int mul;
           int sum;
           int div;
           int sub;
           int mod;

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        x = input.nextInt();
        System.out.println("Enter the second number: ");
        y = input.nextInt();

        input.close();

        mul = x * y;
        sum = x + y;
        div = x / y;
        sub = x - y;
        mod = x % y;

        System.out.printf("%d * %d = %d",x,y,mul);
        System.out.println("");
        System.out.printf("%d + %d = %d",x,y,sum);
         System.out.println("");
        System.out.printf("%d / %d = %d",x,y,div);
         System.out.println("");
        System.out.printf("%d - %d = %d",x,y,sub);
         System.out.println("");
        System.out.printf("%d mod %d = %d",x,y,mod);
    }
}
