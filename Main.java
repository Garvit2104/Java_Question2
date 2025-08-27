import java.util.*;

public class Main {
  public static void Swap(int[] arr, int index1, int index2){
    
      int temp = arr[index1];
      arr[index1] = arr[index2];
      arr[index2] = temp;
    
  }
    public static void main(String[] args) {
      int[] arr = {4,1,5,2,3}; 
      int start = 0;
      
      while(start < arr.length){
        int smallest = arr[start];
        int end = start;
        for(int i = start; i < arr.length; i++ ){
          if(arr[i] < smallest){
            smallest = arr[i];
            
            end = i;
          }
        }
        if(end != start){
        Swap(arr, start, end);
          
        }
      start++;
        
      }
      for(int i = 0; i < arr.length; i++){
        System.out.print(arr[i] + " ");
        
      }
  }
}