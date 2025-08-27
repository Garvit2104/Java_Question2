import java.util.Scanner;

public class LeapYear{
    public static boolean isLeapYear(int num){

        if((num % 4 == 0 && num % 100 != 0) || (num % 4 == 0 && num % 100 == 0 && num % 400 == 0)){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Enter a year you want to check for Leap Year");
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(isLeapYear(num)){
            System.out.println("Given year is Leap year");
        }
        else{
            System.out.println("Given year is not a leap year");
        }
    }
}