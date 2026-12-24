import java.util.Scanner;

public class tomandJerryChase {
    public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		
		while (t-- > 0) {
		    int x = sc.nextInt(); // Speed of Jerry
		    int y = sc.nextInt(); // Speed of Tom
		    
		    // Tom can catch Jerry only if Tom's speed is greater than Jerry's speed
		    if (y > x) {
		        System.out.println("YES");
		    } else {
		        System.out.println("NO");
		    }
		}
	}
}
