import java.util.Scanner;

public class gameLevelSelector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the level you want to play (1-5):");
        int level = sc.nextInt();

        switch (level) {
            case 1:
                System.out.println("You selected Level 1.");
                break;
            case 2:
                System.out.println("You selected Level 2.");
                break;
            case 3:
                System.out.println("You selected Level 3.");
                break;
            case 4:
                System.out.println("You selected Level 4.");
                break;
            case 5:
                System.out.println("You selected Level 5.");
                break;
            default:
                System.out.println("Invalid level number.");
        }

        sc.close();
    }
}
