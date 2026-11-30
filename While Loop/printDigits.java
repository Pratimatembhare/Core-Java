import java.util.Scanner;

public class printDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println("The digits of the number " + n + " are:");
        while (n > 0) {
            int digit = n % 10;
            System.out.println(digit);
            n /= 10;
        }
        sc.close();
    }
}
