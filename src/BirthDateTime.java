import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int year = InputHelper.getRangedInt(scan, "Enter birth year (1950–2010):", 1950, 2010);
        int month = InputHelper.getRangedInt(scan, "Enter birth month (1–12):", 1, 12);

        int day;
        switch (month) {
            case 2:
                day = InputHelper.getRangedInt(scan, "Enter day (1–29):", 1, 29);
                break;
            case 4: case 6: case 9: case 11:
                day = InputHelper.getRangedInt(scan, "Enter day (1–30):", 1, 30);
                break;
            default:
                day = InputHelper.getRangedInt(scan, "Enter day (1–31):", 1, 31);
        }

        int hour = InputHelper.getRangedInt(scan, "Enter hour (1–24):", 1, 24);
        int minute = InputHelper.getRangedInt(scan, "Enter minute (1–59):", 1, 59);

        System.out.println("You entered:");
        System.out.println("Year: " + year);
        System.out.println("Month: " + month);
        System.out.println("Day: " + day);
        System.out.println("Hour: " + hour);
        System.out.println("Minute: " + minute);
    }
}
