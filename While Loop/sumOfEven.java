import java.util.Scanner;

public class sumOfEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate the sum of even numbers up to that number:");
        int num = sc.nextInt();
        int sum = 0;
        int i = 2; // Start from the first even number

        while (i <= num) {
            sum += i;
            i += 2; // Increment by 2 to get the next even number
        }

        System.out.println("Sum of even numbers up to " + num + " is: " + sum);
        sc.close();
    }
}
