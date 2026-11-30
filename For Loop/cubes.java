import java.util.Scanner;

public class cubes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate its cube:");
        int num = sc.nextInt();
        int cube = num * num * num;

        System.out.println("Cube of " + num + " is: " + cube);
        sc.close();
    }
}
