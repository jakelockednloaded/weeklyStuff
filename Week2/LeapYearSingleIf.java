import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("LeapYear program works only for year >= 1582 (Gregorian calendar).");
            input.close();
            return;
        }

        boolean isLeapYear = (year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0));

        if (isLeapYear) {
            System.out.println("Year is a Leap Year");
        } else {
            System.out.println("Year is not a Leap Year");
        }

        input.close();
    }
}