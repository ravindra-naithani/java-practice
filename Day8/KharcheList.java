import java.util.*;
import java.util.ArrayList;

public class KharcheList {

    public static void main(String args[]){
     
     double total = 0;

     ArrayList<Integer> kharche = new ArrayList<>();
     kharche.add(200);
     kharche.add(450);
     kharche.add(120);
     kharche.add(600);
     kharche.add(300);
     kharche.add(800);
     for(int i=0; i<kharche.size();i++){
       total = total+kharche.get(i);
     }
     
     System.out.println("Total Spend days: " + (kharche.size()));
     System.out.println("Total Spend in these days: "+(total));
     System.out.println("Average Spend in these days: "+ (total/kharche.size()));
    
     }
}
