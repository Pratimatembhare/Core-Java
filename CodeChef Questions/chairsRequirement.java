import java.util.Scanner;

public class chairsRequirement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int X = sc.nextInt();
            int Y = sc.nextInt();

            if (X > Y) {
                System.out.println(X - Y);
            } else {
                System.out.println(0);
            }
        }

        sc.close();
    }
}
