import java.util.Scanner;

public class FibonacciChecker {

    public static boolean isFibonacci(int num) {
        if (num <= 1) return false; 

        int a = 0, b = 1;
        while (b <= num) {
            if (b == num){
                return true;
            }     
            int temp = b;
            b = a + b;
            a = temp;
        }
        return false;
    }
    
    public static int sumEvenFibonacci(int num) {
        int a = 0, b = 1, sum = 0;
        while (b < num) {
            if (b % 2 == 0) {
                sum += b;
            }
            int temp = b;
            b = a + b;
            a = temp;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Enter a number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (isFibonacci(num)) {
            System.out.println(num);
        } else {
            System.out.println(sumEvenFibonacci(num));
        }
    }
}
