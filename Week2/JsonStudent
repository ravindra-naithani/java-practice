import java.util.ArrayList;

public class JsonStudent{

String name;
int marks;

String toJson(){
String p = "\"";
String json1 = "{ " + p + "name"+p+":"+p+name+p+",";
String json2 = p + "marks"+p+":"+ marks+"}";
  return json1+json2;
}

public static void main (String args[]){
  JsonStudent st = new JsonStudent();
  String name[]= {"Aman","Riya","Kabir"};
  int marks[]={82,45,28};
  String json = "[";
  for(int i=0;i<name.length;i++){
    st.name = name[i];
    st.marks = marks[i];
    json = json+ st.toJson();
    if(i < name.length-1){
      json = json + ",";
    }
    json = json + "]";
    System.out.println(json);
    }
    
  }
  
}
