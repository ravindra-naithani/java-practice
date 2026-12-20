import java.util.*;

public class Marks {
    public static void main(String[] args) {
      int[] marks = {72, 35, 90, 28, 55};
      int counter =0;
      for(int i=0; i<marks.length; i++){
        if(marks[i]>=40){
          System.out.println("Student: "+(i+1)+ " pass");
          counter++;
        }
        else{
          System.out.println("Student:"+(i+1)+" fail");
        }
        
      }
      System.out.println("Total Students Pass = " + counter);
    }
}
