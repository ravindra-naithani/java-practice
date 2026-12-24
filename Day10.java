import java.util.*;

public class Day10 {
 static String StudentJson(String name, int marks){
        String q= "\"";
        boolean pass= false;
        if(marks>=33){
         pass = true;
        }
        else{
          pass = false;
        }
        String part1 = "{"+q+"name"+q+":" +q+ name+ q;
        String part2 = "," + q +"marks"+q+":"+marks;
        String part3 = "," + q + "pass"+q+":" + pass+"}";
        return part1+part2+part3;
        
  }

    public static void main(String args[]){
      
      System.out.println(StudentJson("Atharv",88));
      System.out.println(StudentJson("Ravi",38));
      System.out.println(StudentJson("Mohan", 20));
    }
}
