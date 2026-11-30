import java.util.Scanner;

public class currencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount in USD:");
        double amount = sc.nextDouble();
        System.out.println("Enter the currency to convert to (EUR, GBP, JPY):");
        String currency = sc.next().toUpperCase();

        switch (currency) {
            case "EUR":
                System.out.println(amount + " USD is " + (amount * 0.85) + " EUR.");
                break;
            case "GBP":
                System.out.println(amount + " USD is " + (amount * 0.75) + " GBP.");
                break;
            case "JPY":
                System.out.println(amount + " USD is " + (amount * 110.0) + " JPY.");
                break;
            default:
                System.out.println("Invalid currency.");
        }

        sc.close();
    }
}
