import java.util.ArrayList;

public class Day12{

  static String getText(String json){
    String key = "\"text\":\"";
    int start = json.indexOf(key);
    if(start == -1){
    return "";
    }
    start = start + key.length();
    int end = json.indexOf("\"",start);
    return json.substring(start,end);
  }
  static String getStopReason(String json){
    String key = "\"stop_reason\":\"";
    int start = json.indexOf(key);
    if(start==-1){
      return "";
    }
    start = start+key.length();
    int end = json.indexOf("\"",start);
    return json.substring(start,end);
    
  }

  public static void main (String args[]){
    String body = "{\"role\":\"assistant\",\"content\":[{\"type\":\"text\",\"text\":\"Namaste Ravindra!\"}],\"stop_reason\":\"end_turn\"}";
    String jawab = getText(body);
    String stopReason= getStopReason(body);
    if(jawab.equals("")){
      System.out.println("Gadbad: response mein jawab hi nahi hai");
    }
    else if(stopReason.equals("max_tokens")){
      System.out.println("Jawab adhoora hai");
    }
    else{
      System.out.println("jawab poora hai");
      System.out.println("AI: " + jawab);
    }
  }
}
