import java.util.Scanner;

public class t1_3 {
    public static void bubble(int[] a, int n) {
        for (int i = n-2; i > -1; i--) {
            for (int j = 0; j < i + 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }    
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("\n\nEnter number of integer elements to be sorted: ");
        int n = scan.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("\n\nEnter integer value for element no. %d: ", i + 1);
            a[i] = scan.nextInt();
        }

        bubble(a, n);
        System.out.print("\n\nFinally sorted array is: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d  ", a[i]);
        }
    }
}
