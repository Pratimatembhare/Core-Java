import java.util.Scanner;

public class reverseCounting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to start reverse counting:");
        int num = sc.nextInt();

        while (num >= 1) {
            System.out.println(num);
            num--;
        }

        sc.close();
    }
}
