import java.util.Scanner;
// do while loop
public class printNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print:");
        int num = sc.nextInt();
        int i = 1;
        do {
            System.out.println(i);
            i++;
        } while (i <= num);
        sc.close();
    }
}
