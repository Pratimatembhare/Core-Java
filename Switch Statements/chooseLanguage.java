import java.util.Scanner;

public class chooseLanguage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the language code (1 for English, 2 for Spanish, 3 for French):");
        int languageCode = sc.nextInt();

        switch (languageCode) {
            case 1:
                System.out.println("Hello!");
                break;
            case 2:
                System.out.println("¡Hola!");
                break;
            case 3:
                System.out.println("Bonjour!");
                break;
            default:
                System.out.println("Invalid language code.");
                break;
        }

        sc.close();
    }
}
