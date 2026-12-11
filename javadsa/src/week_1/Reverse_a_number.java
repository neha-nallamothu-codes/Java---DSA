/*Program 6: Reverse a Number

Example:
Input	Output
1234	4321
567	765
120	021

Your learning objectives
1. Understand the while loop.
2. Understand the modulus operator %.
3. Understand integer division /.
4. Build the reverse-number logic yourself.*/

import java.util.Scanner;
public class Reverse_a_number{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num= sc.nextInt();
         int rev=0;
        while(num>0) {
            int rem= num%10;
            rev=(rev*10)+rem;
            num=num/10;
          
        }
        System.out.println(rev);
        sc.close();
       

    }
}

