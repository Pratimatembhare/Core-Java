package Pattern;

public class invertedNumberTriangle {
    public static void main(String[] args) {
        int rows = 5; // You can change this value to adjust the number of rows
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
