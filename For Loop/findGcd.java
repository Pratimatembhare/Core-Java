import java.util.Scanner;

public class findGcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to find their GCD:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        for (int i = Math.min(num1, num2); i >= 1; i--) {
            if (num1 % i == 0 && num2 % i == 0) {
                System.out.println("GCD: " + i);
                break;
            }
        }

        sc.close();
    }
}
