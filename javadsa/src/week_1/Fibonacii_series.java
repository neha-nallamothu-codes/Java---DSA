import java.util.Scanner;
public class Fibonacii_series{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of terms: ");
        int n = sc.nextInt();
        int a=0;
        int b=1;
        int c=a+b;
        
        if (n <= 0) {
                 System.out.println("Enter a positive number");
        } else {
             for (int i = 1; i <= n; i++) {
                  System.out.print(a + " ");
                  c = a + b;
                  a = b;
                  b = c;
             }
    
       }
       sc.close();
        
    }
}