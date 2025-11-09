package Javaexercise;

import java.util.Scanner;

public class sum {
     public static void main(String[] args) {
         int x;
         int y;
         int sum;
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the first number: ");
         x = input.nextInt();
         System.out.println("Enter the second number: ");
         y = input.nextInt();

         input.close();

         sum = x + y; 
         
         System.out.printf("%d + %d = %d",x,y,sum);
          
     }
}
