<<<<<<< HEAD
import java.util.Scanner;
public class difficultyRatingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int N = sc.nextInt();
            int[] ratings = new int[N];
            for(int i = 0; i < N; i++){
                ratings[i] = sc.nextInt();
            }
            // Sort the ratings in descending order
            for(int i = 0; i < N-1; i++){
                for(int j = 0; j < N-1-i; j++){
                    if(ratings[j] < ratings[j+1]){
                        int temp = ratings[j];
                        ratings[j] = ratings[j+1];
                        ratings[j+1] = temp;
                    }
                }
            }
            // Print the sorted ratings
            for(int i = 0; i < N; i++){
                System.out.print(ratings[i] + " ");
            }
            System.out.println();
        }
    }
}
=======
import java.util.Scanner;
public class difficultyRatingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int N = sc.nextInt();
            int[] ratings = new int[N];
            for(int i = 0; i < N; i++){
                ratings[i] = sc.nextInt();
            }
            // Sort the ratings in descending order
            for(int i = 0; i < N-1; i++){
                for(int j = 0; j < N-1-i; j++){
                    if(ratings[j] < ratings[j+1]){
                        int temp = ratings[j];
                        ratings[j] = ratings[j+1];
                        ratings[j+1] = temp;
                    }
                }
            }
            // Print the sorted ratings
            for(int i = 0; i < N; i++){
                System.out.print(ratings[i] + " ");
            }
            System.out.println();
        }
    }
}
>>>>>>> af4a24b (Added CodeChef folder)
