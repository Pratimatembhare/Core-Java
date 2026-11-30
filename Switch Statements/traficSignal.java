import java.util.Scanner;

public class traficSignal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the traffic signal (red/yellow/green): ");
        String signal = scanner.nextLine();

        switch (signal) {
            case "red":
                System.out.println("Stop");
                break;
            case "yellow":
                System.out.println("Get Ready");
                break;
            case "green":
                System.out.println("Go");
                break;
            default:
                System.out.println("Invalid signal");
        }
    }
}
