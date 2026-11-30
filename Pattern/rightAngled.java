// This program prints a right-angled triangle pattern using asterisks (*)
package Pattern;
public class rightAngled {
    public static void main(String[] args) {
        int rows = 5; // You can change this value to adjust the number of rows
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}