import java.util.Scanner;

public class countingWords {
    public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int T = sc.nextInt();
	while(T-->0){
	    int N = sc.nextInt();
	    int M = sc.nextInt();
	    int total = (N * M);
	    System.out.println(total);
	}

	}
}
