import java.util.Arrays;

public class Power2 {
    public static void main(String args[]){
        int[] arr = {1, 0, 4, 9, 6, 16};
        Arrays.sort(arr);

        int count = 0;
        
        int sum = 1;
        for(int i = 0; i < arr.length; i++){
            while(sum <= arr[i]){
                if(arr[i] == sum){
                    count++;
                    break;
                }
                else if(arr[i] != sum && sum <= arr[i]){
                    sum *= 2; 
                }
            }
           
        }
    System.out.println(count);
    }
}
