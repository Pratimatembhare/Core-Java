import java.util.Scanner;

public class seasonMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the month number (1-12):");
        int month = sc.nextInt();

        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("It's Winter.");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("It's Spring.");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("It's Summer.");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("It's Autumn.");
                break;
            default:
                System.out.println("Invalid month number.");
        }

        sc.close();
    }
}
