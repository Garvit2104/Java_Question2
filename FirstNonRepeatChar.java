public class FirstNonRepeatChar {
    public static void main(String[] args) {
        String str = "amazom";
        char[] ch = str.toCharArray();
        int n = ch.length;
        
        for(int i = 0; i < n; i++){
            int count = 0;
            for(int j = 0; j < n; j++){               // a m a z o m 
                if(ch[i] == ch[j] && i != j){
                   count++;
                }
            }
            if(count==0)
            {
                System.out.println(ch[i]);
                break;
            }
        }
       
    }
}
