import java.util.Scanner;

public class productDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find the product of its digits:");
        int num = sc.nextInt();
        int product = 1;

        while (num > 0) {
            int digit = num % 10;
            product *= digit;
            num /= 10;
        }

        System.out.println("Product of digits: " + product);
        sc.close();
    }
}
