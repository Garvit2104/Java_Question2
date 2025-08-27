import java.util.ArrayList;
import java.util.List;
public class FizzBuzz {
    public static void main(String[] args) {
        int num = 100;
        List<Integer> ls = new ArrayList<>();

        for(int i = 1; i < num; i++){
            if((i % 3 == 0) || (i % 5 == 0)){
                ls.add(i);
            }
        }
        int sum = 0;
        for(int i : ls){
            sum += i;
        }
        System.out.println(sum);
    }
}
