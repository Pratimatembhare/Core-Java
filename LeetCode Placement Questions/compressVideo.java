<<<<<<< HEAD
import java.util.Scanner;   
public class compressVideo {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int T = sc.nextInt();
    while(T-->0){
        int N = sc.nextInt();
        String S = sc.next();
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for(int i = 1; i < N; i++){
            if(S.charAt(i) == S.charAt(i-1)){
                count++;
            }else{
                sb.append(S.charAt(i-1));
                sb.append(count);
                count = 1;
            }
        }
        sb.append(S.charAt(N-1));
        sb.append(count);
        System.out.println(sb.toString());
    }   
}
}
=======
import java.util.Scanner;   
public class compressVideo {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int T = sc.nextInt();
    while(T-->0){
        int N = sc.nextInt();
        String S = sc.next();
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for(int i = 1; i < N; i++){
            if(S.charAt(i) == S.charAt(i-1)){
                count++;
            }else{
                sb.append(S.charAt(i-1));
                sb.append(count);
                count = 1;
            }
        }
        sb.append(S.charAt(N-1));
        sb.append(count);
        System.out.println(sb.toString());
    }   
}
}
>>>>>>> af4a24b (Added CodeChef folder)
