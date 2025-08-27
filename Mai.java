import java.util.*;

public class Main {
  public static boolean isFibonacci(int n){
     if(n == 0 || n == 1){
          return true;
      }
      return isPerfectSquare(5*n*n +4) || isPerfectSquare(5*n*n -4);
        
  }
  public static boolean isPerfectSquare(int x){
        int s = (int)Math.sqrt(x);
        return s * s == x;
  }
    public static void main(String[] args) {
      int num = 9;
     
      if(isFibonacci(num)){
        System.out.println(num);
      }
      else{
        
        
        int a = 0;
        int b = 1;
        
        System.out.print(a + " " );
        while(b <= num){
          System.out.print(b + " ");
          int c = a + b;
          a = b; 
          b = c; 
        }
        
      }
  }
}