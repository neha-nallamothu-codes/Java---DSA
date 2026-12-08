
/*Write a Java program that accepts three integer numbers from the user and prints the largest number among them.
Requirements:
1. Take three integer inputs.
2. Compare all three numbers.
3. Print the largest number.
4. Handle cases where two or all three numbers are equal.*/
import java.util.Scanner;
 public class Largestofthree{
     public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         System.out.println("num1: ");
         int num1=sc.nextInt();
         System.out.println("num2: ");
         int num2=sc.nextInt();
         System.out.println("num3: ");
         int num3=sc.nextInt();
         if (num1 == num2 && num2 == num3) {
             System.out.println("All three numbers are equal");
         }
         else if (num1 >= num2 && num1 >= num3) {
             System.out.println(num1 + " is largest");
         }
         else if (num2 >= num1 && num2 >= num3) {
             System.out.println(num2 + " is largest");
         }
         else {
             System.out.println(num3 + " is largest");
         }

         sc.close();
     }
}