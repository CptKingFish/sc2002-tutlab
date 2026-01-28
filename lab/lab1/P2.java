import java.util.Scanner;

public class P2 {

  public static void main(String[] args) {
    char grade;
    Scanner scan = new Scanner(System.in);
    System.out.println("Please input your salary.");
    float salary = scan.nextFloat();
    System.out.println("Please input your merit points.");
    int points = scan.nextInt();

    if (salary >= 800) {
      grade = 'A';
    } else if (salary >= 700) {
      if (points < 20)
        grade = 'B';
      else
        grade = 'A';
    } else if (salary >= 650) {
      grade = 'B';
    } else if (salary >= 600) {
      if (points < 10)
        grade = 'C';
      else
        grade = 'B';
    } else {
      grade = 'C';
    }

    System.out.println("Grade " + grade);
    scan.close();
  }

}
