import java.util.Scanner;

public class gcdNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to find their GCD:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        while (num1 != num2) {
            if (num1 > num2) {
                num1 -= num2;
            } else {
                num2 -= num1;
            }
        }

        System.out.println("GCD: " + num1);
        sc.close();
    }
}
