import java.util.Scanner;

public class evenFactorials {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate the factorial of even numbers up to that number:");
        int num = sc.nextInt();
        int factorial = 1;

        for (int i = 2; i <= num; i += 2) {
            factorial *= i;
        }

        System.out.println("Factorial of even numbers up to " + num + " is: " + factorial);
        sc.close();
    }
}
