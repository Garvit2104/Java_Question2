
import java.util.LinkedHashSet;
import java.util.Set;

public class FirstOccurenceLetter {
    
    public static void main(String[] args) {
        String str = "aabeeccdddaf";
        char[] ch = str.toCharArray();
        Set<Character> mp = new LinkedHashSet<>();

        for(char c : ch){
            mp.add(c);
        }
        
        for(char c : mp){
                System.out.print(c);
     
        }
        
    }
}
