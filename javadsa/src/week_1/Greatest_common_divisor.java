
import java.util.Scanner;
public class Greatest_common_divisor{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter second number: ");
        int num2=sc.nextInt();
        int res= 0;
        for(int i=1;i<=num1 && i<=num2;i++){
            if(num1 % i==0 && num2 % i==0){
                res = i;
            }
        }
        System.out.println("GCD= "+res);
    sc.close();
    }
}