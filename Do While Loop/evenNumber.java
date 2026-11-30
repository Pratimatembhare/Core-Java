import java.util.Scanner;
// 7. Print even numbers between 1 and N
public class evenNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number N:");
        int n = sc.nextInt();
        int i = 1;

        do {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
            i++;
        } while (i <= n);

        sc.close();
    }
}
