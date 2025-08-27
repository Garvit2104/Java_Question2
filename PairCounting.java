import java.util.HashMap;
import java.util.Map;

public class PairCounting {
    public static void main(String[] args) {
        int[] arr = {1,1,2,1,2,3,5,3,2};

        Map<Integer, Integer> mp = new HashMap<>();

        for(int i : arr){
            mp.put(i, mp.getOrDefault(i, 0)+1);
        }
        int count = 0;
        for(int i : mp.keySet()){
            if(mp.get(i) > 1){
                count++;
            }
        }
        System.out.println(count);
    }
}
