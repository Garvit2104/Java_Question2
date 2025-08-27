public class ClosestPrime {
    public static boolean isPrime(int num){
        if(num <= 0){
            return false;
        }
        for(int i = 2; i <= num/2; i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int num = 32;
        boolean flag = false;
        int i = num -1;
        int j = num +1;
        while(!flag){

                if(isPrime(num)){
                    System.out.println("Closest Prime number is : " + num);
                    flag = true;
                    break;
                }
                else if(isPrime(i) && isPrime(j)){
                    System.out.println("Closest Prime number are : " + (i) + " " + (j));
                    break;
                
                }
                else if(isPrime(i)){
                    System.out.println("Closest Prime number is : " + (i));
                    break;
        
                }
                else if(isPrime(j)){
                    System.out.println("Closest Prime number is : " + (j));
                    break;
                }
            i--;
            j++;
        }
       
    }
}
