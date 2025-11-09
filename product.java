package Javaexercise;

import java.util.Scanner;

public class product {
    public static void main(String[] args) {
        int x;
        int y;
        int result;

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        x = input.nextInt();
        System.out.println("Enter the second number: ");
        y = input.nextInt();

        input.close();

        result = x * y;

        System.out.printf("%d * %d = %d",x,y,result);
    }
}
