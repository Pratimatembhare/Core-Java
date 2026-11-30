package Pattern;

public class floydsTriangle {
    public static void main(String[] args) {
        int rows = 5; // You can change this value to adjust the number of rows
        int number = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }
    }
}
