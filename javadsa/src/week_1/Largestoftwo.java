/*Find the largest of two numbers.

/*Write a Java program that:
1. Takes two integer inputs from the user.
2. Compares both numbers.
3. Prints the largest number.
4. If both numbers are equal, prints that they are equal.*/
import java.util.Scanner;
public class Largestoftwo {
    public static void main(String args[]){
        System.out.println("Enter first number");
        Scanner sc=new Scanner(System.in);
        int num1= sc.nextInt();
        System.out.println("Enter second number");
        int num2= sc.nextInt();
        if(num1>num2){
            System.out.println(num1 +" is largest number");
        } else if (num1<num2) {
            System.out.println(num2 +" is largest number");
        }else{
            System.out.println("both numbers are equal");
        }

        sc.close();

    }
}