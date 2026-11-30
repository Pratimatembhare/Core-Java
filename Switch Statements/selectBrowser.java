import java.util.Scanner;

public class selectBrowser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the browser name (Chrome, Firefox, Safari, Edge):");
        String browser = sc.nextLine().toLowerCase();

        switch (browser) {
            case "chrome":
                System.out.println("You have selected Chrome.");
                break;
            case "firefox":
                System.out.println("You have selected Firefox.");
                break;
            case "safari":
                System.out.println("You have selected Safari.");
                break;
            case "edge":
                System.out.println("You have selected Edge.");
                break;
            default:
                System.out.println("Invalid browser name.");
        }

        sc.close();
    }
}
