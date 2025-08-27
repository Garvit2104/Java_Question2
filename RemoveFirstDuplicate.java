import java.util.LinkedHashMap;
import java.util.Map;;
public class RemoveFirstDuplicate {
    public static void main(String[] args) {
        String str = "amaozm";
        char[] ch = str.toCharArray();
        Map<Character, Integer> hs = new LinkedHashMap<>();
        for(char c : ch){
            hs.put(c, hs.getOrDefault(c, 0)+1);
        }
        for (Map.Entry<Character, Integer> entry : hs.entrySet()) {
        System.out.println("Character: " + entry.getKey() + ", Frequency: " + entry.getValue());
        }
        boolean found = false;
        for(char c : ch){
            if(hs.get(c) == 1){
                System.out.println(c);
                found = true;
                break;
            }    
        }
        if(!found){
            System.out.println("Empty");
        }


    }
}
