import java.util.*;

public class P2_Squares {
    public static void main(String[] args) {
      int total = 0;
      for(int i=1; i<=10; i++){
        int square = i*i;
        System.out.println(i + " square is = "+ square);
        total = total + square;
      }
      System.out.println("Total = " + total);
    }
}
