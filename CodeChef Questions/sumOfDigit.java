import java.util.Scanner;

public class sumOfDigit {
    public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		while(T-->0){
		    int N = sc.nextInt();
		    int sum = 0;
		    while(N>0){
		        int digit = N % 10;
		        sum = sum + digit;
		        N = N/10;
		        
		    }
		     System.out.println(sum);
		}

	}
}
