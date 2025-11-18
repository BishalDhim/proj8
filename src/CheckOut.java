import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        double total = 0;
        boolean again = true;

        while (again) {
            double price = InputHelper.getRangedDouble(scan,
                    "Enter the item price ($0.50 – $9.99):",
                    0.50, 9.99);

            total += price;

            String choice = InputHelper.getYNConfirm(scan, "Add another item? (Y/N):");

            if (choice.equalsIgnoreCase("N")) {
                again = false;
            }
        }

        System.out.printf("Total cost: $%.2f%n", total);
    }
}

