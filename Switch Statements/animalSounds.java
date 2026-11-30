import java.util.Scanner;

public class animalSounds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the animal name (dog, cat, cow, lion, elephant):");
        String animal = sc.nextLine().toLowerCase();

        switch (animal) {
            case "dog":
                System.out.println("The dog says: Woof!");
                break;
            case "cat":
                System.out.println("The cat says: Meow!");
                break;
            case "cow":
                System.out.println("The cow says: Moo!");
                break;
            case "lion":
                System.out.println("The lion says: Roar!");
                break;
            case "elephant":
                System.out.println("The elephant says: Trumpet!");
                break;
            default:
                System.out.println("Invalid animal name.");
        }

        sc.close();
    }
}
