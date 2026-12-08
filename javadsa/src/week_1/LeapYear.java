/* Write a Java program to check whether a given year is a leap year.
First, understand these rules:
1. A year divisible by 400 is a leap year.
2. A year divisible by 100 but not 400 is not a leap year.
3. A year divisible by 4 but not 100 is a leap year.
4. All other years are not leap years.*/
import java.util.Scanner;
public class LeapYear{
    public static void main(String[] args){
        System.out.println("Enter year: ");
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if(year%400==0){
            System.out.println("It is leap year");
        }
        else if((year%100 == 0)&&(year%400 !=0 )){
            System.out.println("It is not a leap year");
        }else if((year%4==0)&&(year%100!=0)){
            System.out.println("It is a leap year");
        }else{
            System.out.println("It is not a leap year");
        }
        sc.close();

    }
}