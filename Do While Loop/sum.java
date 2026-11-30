import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate the sum of numbers up to that number:");
        int num = sc.nextInt();
        int sum = 0;

        do {
            sum += num;
            num--;
        } while (num > 0);

        System.out.println("Sum of numbers up to the entered number is: " + sum);
        sc.close();
    }
}
