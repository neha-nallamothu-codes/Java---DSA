
import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        System.out.println("Enter any number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num<=0) {
            System.out.println("Enter a number greater than 0");

        }
        else if((num % 2)==0){
            System.out.println(num+" is even");

        }
        else{
            System.out.println(num+ " is odd");
        }
        sc.close();

    }
   

}