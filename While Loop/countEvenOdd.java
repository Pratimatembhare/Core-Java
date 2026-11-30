import java.util.Scanner;

public class countEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int i = 1;
        int evenCount = 0;
        int oddCount = 0;
        while (i <= n) {
            if (i % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
            i++;
        }
        System.out.println("Even numbers: " + evenCount);
        System.out.println("Odd numbers: " + oddCount);
        sc.close();
    }
}
