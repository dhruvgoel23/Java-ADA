import java.util.*;
    public class demo2{
        public static void printFactorial (int n){
    
            if (n < 0){ 
            System.out.println( "invalid Number");
            return;
            }
        int factorial = 1;
            for (int i = 1; i <= n; i--) {
            factorial= factorial * i;
        }
        System.out.println(factorial);
        return;
    }
    
        public static void main(String arg[]){
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
    
            printFactorial(n);
        }
    }
