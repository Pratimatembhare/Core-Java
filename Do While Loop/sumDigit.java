import java.util.Scanner;

public class sumDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate the sum of its digits:");
        int num = sc.nextInt();
        int sum = 0;

        do {
            sum += num % 10;
            num /= 10;
        } while (num > 0);

        System.out.println("Sum of digits: " + sum);
        sc.close();
    }
}
