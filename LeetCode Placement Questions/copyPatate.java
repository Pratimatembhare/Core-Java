<<<<<<< HEAD

import java.util.Scanner;

public class copyPatate{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int N = sc.nextInt();
            int M = sc.nextInt();

            String A = sc.next();

            // Count total ones in original string
            int ones = 0;

            for (int i = 0; i < N; i++) {
                if (A.charAt(i) == '1') {
                    ones++;
                }
            }

            // Case 1: All characters are zero
            if (ones == 0) {
                System.out.println((long) N * M);
                continue;
            }

            // Total ones in repeated string
            long totalOnes = (long) ones * M;

            // Case 2: Odd total ones
            if (totalOnes % 2 != 0) {
                System.out.println(0);
                continue;
            }

            // Required prefix count
            long target = totalOnes / 2;

            long prefix = 0;
            long answer = 0;

            // Check positions in one original copy
            for (int i = 0; i < N; i++) {

                if (A.charAt(i) == '1') {
                    prefix++;
                }

                long diff = target - prefix;

                if (diff >= 0 && diff % ones == 0) {

                    long copies = diff / ones;

                    if (copies < M) {
                        answer++;
                    }
                }
            }

            System.out.println(answer);
        }

        sc.close();
    }
}
=======

import java.util.Scanner;

public class copyPatate{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int N = sc.nextInt();
            int M = sc.nextInt();

            String A = sc.next();

            // Count total ones in original string
            int ones = 0;

            for (int i = 0; i < N; i++) {
                if (A.charAt(i) == '1') {
                    ones++;
                }
            }

            // Case 1: All characters are zero
            if (ones == 0) {
                System.out.println((long) N * M);
                continue;
            }

            // Total ones in repeated string
            long totalOnes = (long) ones * M;

            // Case 2: Odd total ones
            if (totalOnes % 2 != 0) {
                System.out.println(0);
                continue;
            }

            // Required prefix count
            long target = totalOnes / 2;

            long prefix = 0;
            long answer = 0;

            // Check positions in one original copy
            for (int i = 0; i < N; i++) {

                if (A.charAt(i) == '1') {
                    prefix++;
                }

                long diff = target - prefix;

                if (diff >= 0 && diff % ones == 0) {

                    long copies = diff / ones;

                    if (copies < M) {
                        answer++;
                    }
                }
            }

            System.out.println(answer);
        }

        sc.close();
    }
}
>>>>>>> af4a24b (Added CodeChef folder)
