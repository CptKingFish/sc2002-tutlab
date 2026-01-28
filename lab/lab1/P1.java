
import java.util.Scanner;

public class P1 {

  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.println("Input choice of movie: (A - Action, C - Comedy, D - Drama)");
    String c = scan.nextLine();

    switch (c) {
      case "A":
      case "a":
        System.out.println("Action movie fan");
        break;
      case "C":
      case "c":
        System.out.println("Comedy movie fan");
        break;
      case "D":
      case "d":
        System.out.println("Drama movie fan");
        break;
      default:
        System.out.println("Invalid choice");
    }

    scan.close();
  }

}
