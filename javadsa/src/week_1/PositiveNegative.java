//Write a Java program that accepts an integer and identifies
// whether it is positive, negative or zero.
import java.util.Scanner;
public class PositiveNegative{
    public static void main(String args[]){
        System.out.println("Enter any number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if (num==0){
            System.out.println("zero");
        } else if (num>0) {
            System.out.println(" positive number");
        }else{
            System.out.println("negative number");
        }
        sc.close();
    }
}