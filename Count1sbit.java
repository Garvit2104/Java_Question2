public class Count1sbit {
    public static void main(String[] args) {
        int input = 10;
        int count = 0;

        while(input > 0){
            int rem = input%2;
            if(rem  == 1){
                count++;
            }
            input = input/2;
        }
        System.out.println(count);
    }
}
