/*Problem 7: Check whether a number is a palindrome
A palindrome number is a number that remains the same when its digits are reversed.

Examples:
Input	Output
121	Palindrome
123	Not Palindrome
madam (not a number)	—
1221	Palindrome
1234	Not Palindrome

Your learning objectives
1. Understand how to preserve the original number.
2. Use a while loop.
3. Extract digits using %.
4. Reverse a number.
5. Compare two numbers using if-else.
Your task
Create a Java file:

Palindrome_number.java*/


import java.util.Scanner;
public class Palindrome_number{
        public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num= sc.nextInt();
        int original = num;
        int rev=0;
        while(num>0){
            int rem=num%10;
            rev=(rev*10)+rem;
            num=num/10;
            
        }
        System.out.println(rev);

        if (original == rev){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
        sc.close();
    }
}
