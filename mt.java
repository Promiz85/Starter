package Javaexercise;

import java.util.Scanner;

public class mt {
    public static void main(String[] args) {
        int num;
        System.out.println("Enter the number to be multiplied: ");
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();

        for(int i = 1; i <= 10; i++)
        System.out.println(num + " * " + i + " = " + (num * i));
    }
}
