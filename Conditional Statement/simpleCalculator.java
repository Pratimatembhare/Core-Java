
import java.util.Scanner;

public class simpleCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter operator (+, -, *, /):");
        char op = sc.next().charAt(0);

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        if (op == '+') {
            System.out.println("Result: " + (num1 + num2));
        }
        else if (op == '-') {
            System.out.println("Result: " + (num1 - num2));
        }
        else if (op == '*') {
            System.out.println("Result: " + (num1 * num2));
        }
        else if (op == '/') {
            if (num2 != 0) {
                System.out.println("Result: " + (num1 / num2));
            }
            else {
                System.out.println("Cannot divide by zero");
            }
        }
        else {
            System.out.println("Invalid Operator");
        }

        sc.close();
    }
}
