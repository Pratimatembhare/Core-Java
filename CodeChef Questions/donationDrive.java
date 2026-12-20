import java.util.Scanner;

public class donationDrive {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int i = 0; i < T; i++) {
            int N = sc.nextInt();
            int X = sc.nextInt(); 
            int remaining = N - X;
            System.out.println(remaining);
        }

    }
}

