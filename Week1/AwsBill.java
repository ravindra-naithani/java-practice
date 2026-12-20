import java.util.*;

public class AwsBill {
    public static void main(String[] args) {
    double[] bill = {0.0, 0.0, 0.02, 0.0, 0.0, 0.01, 0.0};
    double total =0.0;
      for(int i=0; i<bill.length; i++){
        if(bill[i]>0.0){
          System.out.println("Alert: Day "+ (i+1) + "bill is "+ bill[i]);
        }
        total = total + bill[i];
      }
      System.out.println("Total Bill of AWS in week= " + total);
        if(total == 0){
          System.out.println("Sab safe hai, Free Tier mein ho.");
        } else {
            System.out.println("Zero spend budget email bhejega!");
        }
    }
}
