import java.util.Scanner;

public class fibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of terms for the Fibonacci series:");
        int n = sc.nextInt();
        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");
        int i = 0;
        do {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
            i++;
        } while (i < n);

        sc.close();
    }           
}
