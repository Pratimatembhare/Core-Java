import java.util.Scanner;

public class pieceMoves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the piece name (king, queen, bishop, knight, rook, pawn):");
        String piece = sc.nextLine().toLowerCase();

        switch (piece) {
            case "king":
                System.out.println("The king can move one square in any direction.");
                break;
            case "queen":
                System.out.println("The queen can move any number of squares in any direction.");
                break;
            case "bishop":
                System.out.println("The bishop can move diagonally any number of squares.");
                break;
            case "knight":
                System.out.println("The knight moves in an L-shape: two squares in one direction and then one square perpendicular.");
                break;
            case "rook":
                System.out.println("The rook can move any number of squares horizontally or vertically.");
                break;
            case "pawn":
                System.out.println("The pawn moves forward one square, but captures diagonally. On its first move, it can move forward two squares.");
                break;
            default:
                System.out.println("Invalid piece name.");
        }

        sc.close();
    }
}
