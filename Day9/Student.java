import java.util.*;

class Student{
  String name;
  int marks;
  
  String result(){
    if(marks>=33){
    
    return "pass";
      
    }
    else{
      return "fail";
    }
  }
}

public class Main {

    public static void main(String args[]){
      Student s1 = new Student();
      s1.name = "Rahul";
      s1.marks = 50;
      
      
      Student s2 = new Student();
      s2.name = "Nitin";
      s2.marks = 30;

      Student s3 = new Student();
      s3.name = "Amit";
      s3.marks = 33;
      
      System.out.println(s1.name+ ": "+ s1.result());
      System.out.println(s2.name+": "+ s2.result()); 
      System.out.println(s3.name+ ": "+ s3.result());
     }
}
