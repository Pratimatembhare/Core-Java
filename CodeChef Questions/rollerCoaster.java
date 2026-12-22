import java.util.Scanner;
public class rollerCoaster {
    public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t = sc.nextInt();
	while(t-->0){
    int X = sc.nextInt();
	int H = sc.nextInt();
	if(X>=H){
	    System.out.println("YES");
	}else{
	    System.out.println("NO");
	}
}
    }
}
