package Pattern;

public class rightAlignedTriangle {
    public static void main(String[] args) {
        int rows = 5; // You can change this value to adjust the number of rows
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print("  "); // Print spaces for alignment
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
