import java.util.*;

public class MaxTemp {
    public static void main(String[] args) {
    int[] temp = {18, 21, 16, 24, 19, 22, 20};
    int max = temp[0];
      for(int i=0; i<temp.length; i++){
        if(temp[i]>max){
          max = temp[i];
        }
        
      }
      System.out.println("Maximum Temperature in week= " + max);
    }
}
