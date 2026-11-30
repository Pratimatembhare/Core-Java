import java.util.Scanner;

public class zodiacSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your birth month (1-12):");
        int month = sc.nextInt();
        System.out.println("Enter your birth day (1-31):");
        int day = sc.nextInt();

        String zodiacSign = "";

        switch (month) {
            case 1:
                zodiacSign = (day <= 19) ? "Capricorn" : "Aquarius";
                break;
            case 2:
                zodiacSign = (day <= 18) ? "Aquarius" : "Pisces";
                break;
            case 3:
                zodiacSign = (day <= 20) ? "Pisces" : "Aries";
                break;
            case 4:
                zodiacSign = (day <= 19) ? "Aries" : "Taurus";
                break;
            case 5:
                zodiacSign = (day <= 20) ? "Taurus" : "Gemini";
                break;
            case 6:
                zodiacSign = (day <= 20) ? "Gemini" : "Cancer";
                break;
            case 7:
                zodiacSign = (day <= 22) ? "Cancer" : "Leo";
                break;
            case 8:
                zodiacSign = (day <= 22) ? "Leo" : "Virgo";
                break;
            case 9:
                zodiacSign = (day <= 22) ? "Virgo" : "Libra";
                break;
            case 10:
                zodiacSign = (day <= 22) ? "Libra" : "Scorpio";
                break;
            case 11:
                zodiacSign = (day <= 21) ? "Scorpio" : "Sagittarius";
                break;
            case 12:
                zodiacSign = (day <= 21) ? "Sagittarius" : "Capricorn";
                break;
            default:
                System.out.println("Invalid month number.");
        }

        if (!zodiacSign.isEmpty()) {
            System.out.println("Your Zodiac Sign is: " + zodiacSign);
        }

        sc.close();
    }
}
