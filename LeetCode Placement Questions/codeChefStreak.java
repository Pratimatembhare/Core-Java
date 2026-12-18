<<<<<<< HEAD

import java.util.Scanner;
public class codeChefStreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int N = sc.nextInt();
            int[] streaks = new int[N];
            for(int i = 0; i < N; i++){
                streaks[i] = sc.nextInt();
            }
            // Find the maximum streak
            int maxStreak = 0;
            for(int i = 0; i < N; i++){
                maxStreak = Math.max(maxStreak, streaks[i]);
            }
            System.out.println(maxStreak);
        }
    }
}
=======

import java.util.Scanner;
public class codeChefStreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int N = sc.nextInt();
            int[] streaks = new int[N];
            for(int i = 0; i < N; i++){
                streaks[i] = sc.nextInt();
            }
            // Find the maximum streak
            int maxStreak = 0;
            for(int i = 0; i < N; i++){
                maxStreak = Math.max(maxStreak, streaks[i]);
            }
            System.out.println(maxStreak);
        }
    }
}
>>>>>>> af4a24b (Added CodeChef folder)
