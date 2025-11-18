import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int favInt = InputHelper.getInt(scan, "Enter your favorite int:");
        double favDouble = InputHelper.getDouble(scan, "Enter your favorite double:");

        System.out.printf("Your favorite int is %d and your favorite double is %.1f%n",
                favInt, favDouble);
    }
}

