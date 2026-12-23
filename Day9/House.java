import java.util.*;
import java.util.ArrayList;

class House{
  String city;
  double area;
  double price;
  
  double pricePerSqft(){
    return price/area;
  }
}

public class Main {

    public static void main(String args[]){
      House h1 = new House();
      h1.city = "Delhi";
      h1.area = 1000;
      h1.price = 5000000;
      
      House h2 = new House();
      h2.city = "Jaipur";
      h2.area = 1200;
      h2.price = 4000000;
      
      System.out.println(h1.city+ ": "+ h1.pricePerSqft());
      System.out.println(h2.city+": "+ h2.pricePerSqft()); 
     
     }
}
