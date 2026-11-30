import java.util.Scanner;

public class count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int count = 0;
        int i = 1;
        while (i <= n) {
            count++;
            i++;
        }
        System.out.println("The count of numbers from 1 to " + n + " is: " + count);
        sc.close();
    }
}
