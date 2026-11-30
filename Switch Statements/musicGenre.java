import java.util.Scanner;

public class musicGenre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a music genre (pop, rock, jazz, classical):");
        String genre = sc.nextLine().toLowerCase();

        switch (genre) {
            case "pop":
                System.out.println("You selected Pop music.");
                break;
            case "rock":
                System.out.println("You selected Rock music.");
                break;
            case "jazz":
                System.out.println("You selected Jazz music.");
                break;
            case "classical":
                System.out.println("You selected Classical music.");
                break;
            default:
                System.out.println("Invalid music genre.");
        }

        sc.close();
    }
}
