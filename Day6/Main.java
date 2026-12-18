public class Main {
  public static void main(String[] args) {
    int[] kharcha = {250, 350, 450, 500, 650, 750};
    double total = 0;
    double avg = 0.0;

    for (int i = 0; i < kharcha.length; i++) {
      total = total + kharcha[i];
    }
    avg = total / kharcha.length;

    System.out.println("Total Kharcha = " + total);
    System.out.println("Average Kharcha = " + avg);
  }
}
