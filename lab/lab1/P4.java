import java.util.Scanner;

public class P4 {

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    boolean printAA;
    System.out.print("height = ");
    int height = scan.nextInt();

    if (height <= 0) {
      System.out.print("Error input!!");
      scan.close();
      return;
    }

    for (int i = 1; i <= height; i++) {
      printAA = (i % 2 != 0) ? true : false;

      for (int j = 1; j <= i; j++) {
        System.out.print(printAA ? "AA" : "BB");
        printAA = !printAA;
      }
      System.out.println();
    }

    scan.close();
  }
}
