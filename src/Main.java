import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // PSEUDO CODE:
        // Ask user for item price
        // If price >= 100 then shipping = 0
        // Else shipping = price * 0.02
        // total = price + shipping
        // Output shipping and total

        Scanner in = new Scanner(System.in);

        System.out.print("Enter item price: ");
        double price = in.nextDouble();

        double shipping;
        if (price >= 100.0) {
            shipping = 0.0;
        } else {
            shipping = price * 0.02;
        }

        double total = price + shipping;

        System.out.printf("Shipping cost: $%.2f%n", shipping);
        System.out.printf("Total price: $%.2f%n", total);
    }
}
