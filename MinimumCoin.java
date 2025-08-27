import java.util.Scanner;

public class MinimumCoin {
    public static void main(String[] args) {
        System.out.println("Enter Amount u want to exchange: ");
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
  
        int sum5s = amount / 5;   // return quotient
        int rem5s = amount % 5;   // return remainder
        
        if(amount % 5 == 0){
            System.out.println("Minimum no of coin of 5s is "+ sum5s);
        }
        else if(amount % 5 != 0 &&  (amount - sum5s*5) % 2 == 0){
            int count2s = (amount - sum5s*5) / 2;
            System.out.println("Minimum no of 5s coins "+ sum5s + " and 2s coins is "+ count2s);

        }
        else if(amount % 5 != 0 && (amount - sum5s*5) % 2 != 0){
            int newDigit = (amount/5)*5 - 5; 
            int newCoin2s = (amount - newDigit)/2; 
           
            if(((newDigit) + (newCoin2s *2)  == amount)){
                System.out.println("Minimum no of 5s coins "+ ((newDigit/5)) + " 2s coins is "+ newCoin2s);
            }
        }

    }
}
