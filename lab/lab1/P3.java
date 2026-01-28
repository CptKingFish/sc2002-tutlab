import java.util.Scanner;
import java.text.DecimalFormat;

public class P3 {

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    DecimalFormat df = new DecimalFormat("0.0#");
    int start, end, inc;

    System.out.print("starting : ");
    start = scan.nextInt();
    System.out.print("ending : ");
    end = scan.nextInt();
    System.out.print("increment : ");
    inc = scan.nextInt();

    if (start > end || inc < 0) {
      System.out.println("Error input!!");
      scan.close();
      return;
    }

    System.out.println("US$\tS$");
    System.out.println("-".repeat(10));

    for (int i = start; i <= end; i += inc) {
      System.out.println(i + "\t" + df.format(i * 1.82));
    }

    System.out.println();

    System.out.println("US$\tS$");
    System.out.println("-".repeat(10));

    int j = start;
    while (j <= end) {
      System.out.println(j + "\t" + df.format(j * 1.82));
      j += inc;
    }

    System.out.println();

    System.out.println("US$\tS$");
    System.out.println("-".repeat(10));

    int k = start;
    do {
      System.out.println(k + "\t" + df.format(k * 1.82));
      k += inc;
    } while (k <= end);

    scan.close();
  }

}
