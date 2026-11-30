import java.util.Scanner;

public class sumNatuaral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum += i;
            i++;
        }
        System.out.println("The sum of natural numbers up to " + n + " is: " + sum);
        sc.close();
    }
}
