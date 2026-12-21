import java.util.*;

public class passFail {

    static String passFail(int marks){
      if(marks>=33){
        return "Pass";
      }
      else {
        return "Fail";
      }
    }
    public static void main(String[] args) {
     String student1 = passFail(25);
     String student2= passFail(56);
     String student3= passFail(34);
     System.out.println("Result of Student1: " + student1);
     System.out.println("Result of Student2: " + student2);
     System.out.println("Result of Student3: " + student3);
     
    }
    
}
