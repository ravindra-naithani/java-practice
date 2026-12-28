import java.util.ArrayList;

public class Student{

String name;
int marks;

String result(){
  if(marks>=33){
    return "Pass";
  }
  else{
    return "Fail";
  }
}
String grade(){
  if(marks>=75){
    return "A";
  }
  else if(marks>=50){
    return "B";
  }
  else if(marks>=33){
    return "C";
  }
  else{
    return "-";
  }
 }
 static Student makeStudent(String name, int marks){
   Student st = new Student();
   st.name = name;
   st.marks = marks;
   return st;
 }
 

public static void main (String args[]){
  
  ArrayList<Student> s = new ArrayList<Student>();
  s.add(makeStudent("Aman",82));
  s.add(makeStudent("Riya",34));
  s.add(makeStudent("Kabir",28));
  s.add(makeStudent("Meera",67));
  
  for(int i=0;i<s.size();i++){
   Student stu = s.get(i);
   System.out.println(stu.name+" "+stu.result()+" his/her grade is: "+ stu.grade());
    }
  }
  
}
