import java.util.*;

public class P3_Marks {
    public static void main(String[] args) {
      double total = 0;
      int[] marks = {78, 45, 30, 88, 68};
      for(int i=0; i<marks.length; i++){
        total = total + marks[i];
        if(marks[i]<33){
          System.out.println(i+1 + " in this Subject you marks are " + marks[i] + " Failed in this Subject");
        }
        
      }
      System.out.println("Total marks  = " + total);
      System.out.println("Average Marks = " + total/marks.length);
    }
}
