import java.util.HashSet;
import java.util.Set;

public class LongestSubStrings {
    public static void main(String[] args) {
        String str = "abcabcdbbac";
        Set<Character> set = new HashSet<>();

        int left = 0;
        int right = 0;
        int maxLength = 0;

        while(right < str.length()){
            if(!set.contains(str.charAt(right))){
                set.add(str.charAt(right));
                maxLength = Math.max(maxLength, (right - left + 1));
                right++;
            }
            else{
                set.remove(str.charAt(left));
                left++;
            }
        }
        System.out.println(maxLength);
    }
}
