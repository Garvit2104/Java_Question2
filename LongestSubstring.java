public class LongestSubstring {
    public static void main(String[] args) {
        String str = "abcabcbbac";
        char[] ch = str.toCharArray();
        int largest = 0;
        for(int i = 0; i < ch.length; i++){
            String temp = "";
            int count = 0;
            for(int j = i; j < ch.length; j++){
                if(temp.indexOf(ch[j]) == -1){
                    temp += ch[j];
                    count++;
                    if(largest < count){
                        largest = count;
                    }
                }else{

                    break;
                }
            }
        }
        System.out.println("Longest substring without repeating characters: " + largest);
    }
}
