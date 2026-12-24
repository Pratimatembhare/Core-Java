import java.util.Scanner;

public class secondMaxofThreeNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        while (N-- > 0) {

            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            if (A > B && A > C) {
                System.out.println(Math.max(B, C));
            }
            else if (B > A && B > C) {
                System.out.println(Math.max(A, C));
            }
            else {
                System.out.println(Math.max(A, B));
            }
        }

        sc.close();
    }
}
