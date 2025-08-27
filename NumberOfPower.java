public class NumberOfPower {
    public static void main(String[] args) {
        int[] arr = {1, 3, 9, 4, 16, 6};
        int count = 0;
        int n = 100;

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; Math.pow(2, j) <= arr[i]; j++){

                if(arr[i] == (int)Math.pow(2, j)){
                    count++;
                    
                }
            }
        }
        System.out.println(count);
    }
}
