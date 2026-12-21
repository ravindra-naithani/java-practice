import java.util.*;

public class Main {

    static String passFail(int marks){
      if(marks>=33){
        return "Pass";
      }
      else {
        return "Fail";
      }
    }
    public static void main(String[] args) {
     String Student1 = passFail(25);
     String Student2= passFail(56);
     String Student3= passFail(34);
     System.out.println("Result of Student1: " + Student1);
     System.out.println("Result of Student2: " + Student2);
     System.out.println("Result of Student3: " + Student3);
     
    }
    
}
