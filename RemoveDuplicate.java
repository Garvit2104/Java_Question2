import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicate {
    
    public static void main(String[] args) {
        int [] arr = {2,5,5,6,7,7,8,9};
        Map<Integer, Integer> mp = new HashMap<>();


        for(int i : arr){
            mp.put(i, mp.getOrDefault(i, 0)+1);
        }
        for(int i : arr){
            if(mp.get(i) == 1){
                System.out.println(i);
            }
        }
        
    }

    
}
