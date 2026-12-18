<<<<<<< HEAD
import java.util.Scanner;
public class chefConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int N = sc.nextInt();
            String S = sc.next();
            int maxConsecutive = 0;
            int currentConsecutive = 0;
            for(int i = 0; i < N; i++){
                if(S.charAt(i) == '1'){
                    currentConsecutive++;
                    maxConsecutive = Math.max(maxConsecutive, currentConsecutive);
                }else{
                    currentConsecutive = 0;
                }
            }
            System.out.println(maxConsecutive);
        }
    }
}
=======
import java.util.Scanner;
public class chefConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-->0){
            int N = sc.nextInt();
            String S = sc.next();
            int maxConsecutive = 0;
            int currentConsecutive = 0;
            for(int i = 0; i < N; i++){
                if(S.charAt(i) == '1'){
                    currentConsecutive++;
                    maxConsecutive = Math.max(maxConsecutive, currentConsecutive);
                }else{
                    currentConsecutive = 0;
                }
            }
            System.out.println(maxConsecutive);
        }
    }
}
>>>>>>> af4a24b (Added CodeChef folder)
