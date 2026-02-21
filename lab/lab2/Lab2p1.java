import java.util.Scanner;

public class Lab2p1 {
  public static void main(String[] args) {
    int choice;
    Scanner sc = new Scanner(System.in);
    do {
      System.out.println("Perform the following methods:");
      System.out.println("1: miltiplication test");
      System.out.println("2: quotient using division by subtraction");
      System.out.println("3: remainder using division by subtraction");
      System.out.println("4: count the number of digits");
      System.out.println("5: position of a digit");
      System.out.println("6: extract all odd digits");
      System.out.println("7: quit");
      choice = sc.nextInt();
      switch (choice) {
        case 1:
          mulTest(sc);
          break;
        case 2:
          divideCall(sc);
          break;
        case 3:
          modulusCall(sc);
          break;
        case 4:
          countDigitsCall(sc);
          break;
        case 5:
          positionCall(sc);
          break;
        case 6:
          extractOddDigitsCall(sc);
          break;
        case 7:
          System.out.println("Program terminating ….");
      }
    } while (choice < 7);
  }

  /* add method code here */
  public static void mulTest() {
    int correct = 0;

    for (int i = 1; i <= 5; i++) {
      int a = (int) (Math.random() * 9) + 1; // 1..9
      int b = (int) (Math.random() * 9) + 1; // 1..9

      System.out.print("How much is " + a + " times " + b + "? ");
      int ans = sc.nextInt();

      if (ans == a * b) {
        correct++;
      }
    }

    System.out.println(correct + " answers out of 5 are correct.");
  }
}
