import java.util.Scanner;

public class reachTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int X = sc.nextInt();
            int Y = sc.nextInt();

            int result = X - Y;

            System.out.println(result);
        }

        sc.close();
}
}
