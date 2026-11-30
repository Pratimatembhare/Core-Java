import java.util.Scanner;

public class mobilePrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mobile brand:");
        String brand = sc.nextLine();

        switch (brand.toLowerCase()) {
            case "apple":
                System.out.println("The price of Apple mobile is $999.");
                break;
            case "samsung":
                System.out.println("The price of Samsung mobile is $899.");
                break;
            case "oneplus":
                System.out.println("The price of OnePlus mobile is $699.");
                break;
            case "google":
                System.out.println("The price of Google Pixel mobile is $799.");
                break;
            default:
                System.out.println("Brand not recognized. Please enter a valid brand.");
        }

        sc.close();
    }
}
