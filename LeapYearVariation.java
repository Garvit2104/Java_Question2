public class LeapYearVariation {
    public static boolean isLeapYear(int num){
        if((num % 4 == 0 && num % 100 != 0) || (num % 400 == 0)){
            return true;    
        }

        return false;
    }
    public static void nextLeapYear(int leapYear, int n){
        
        int nextLeapYear = leapYear;
       for(int i = 1; i <= n; i++){
           System.out.println(nextLeapYear);
           nextLeapYear += 4;   
        }   
    }
    public static void main(String[] args) {
        int input = 996;
        int nextVal = 4;

        boolean flag = false;

        while(!flag){
            input++;
            if(isLeapYear(input)){
                flag = true;
                break;
            }
        }

    if(flag){
        nextLeapYear(input, nextVal);
    }    

    }
}
