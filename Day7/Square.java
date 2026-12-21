import java.util.*;

public class Square {

    static int square(int n){
      int sq = n*n;
      return sq;
    }
    public static void main(String[] args) {
     int answer = square(25);
     System.out.println(answer);
     System.out.println(square(9));
    }
    
}
