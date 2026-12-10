/*problem: Prime Number
A prime number is a number greater than 1 that is divisible only by 1 and itself.

Examples:
- 2 → Prime
- 7 → Prime
- 9 → Not Prime
- 13 → Prime
- 1 → Not Prime
Your task: Write a Java program to check whether a given number is prime.*/
import java.util.Scanner;

public class Prime_number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = sc.nextInt();

        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        }
        else {
            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime number");
        }
        else {
            System.out.println("Not a prime number");
        }

        sc.close();
    }
}