import java.util.*;

public class P4_Spam {
    public static void main(String[] args) {
      int totalSpams = 0;
      double[] spams = {.2, .75, .9, .4, .5};
      for(int i=0; i<spams.length; i++){
        if(spams[i]>=.5){
          System.out.println(i+1 + " This is a spam email " + spams[i]);
          totalSpams++;
        }
        else {
          System.out.println(i+1 + " This is a safe email "+ spams[i]);
        }
        
      }
      System.out.println("Total spams  = " + totalSpams);
    }
}
