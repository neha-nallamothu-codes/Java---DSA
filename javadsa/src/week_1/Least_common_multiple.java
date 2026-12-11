import java.util.Scanner;
public class Least_common_multiple{
    public static void main(String[] args){
       Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter second number: ");
        int num2=sc.nextInt();
        if( num1<=0 || num2 <=0){
            System.out.println("Enter a positive number");

        }
        int g= 0;
        for(int i=1;i<=num1 && i<=num2;i++){
            if(num1 % i==0 && num2 % i==0){
                g = i;
            }
        }
        int res=(num1*num2)/g;
        System.out.println("LCM= "+ res);
    sc.close();

    }
}

