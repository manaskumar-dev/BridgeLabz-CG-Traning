/*3. Calendar Next-Day Date Rollover Calculator
Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.Year Rollover: December 31 moves to 01-01 of (year + 1).
Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
Sample Input

Current Date: 28-02-2024
Sample Output

Next Date: 29-02-2024 */
import java.util.Scanner;

public class q3NextDayDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking date input
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int days = 31;

        // Checking leap year
        boolean leap = (year % 400 == 0) ||
                       (year % 4 == 0 && year % 100 != 0);

        // Finding total days in the month
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        } else if (month == 2) {
            if (leap)
                days = 29;
            else
                days = 28;
        }

        // Moving to the next day
        day++;

        // Checking if the month ends
        if (day > days) {
            day = 1;
            month++;
        }

        // Checking if the year ends
        if (month > 12) {
            month = 1;
            year++;
        }

        // Printing tomorrow's date
        System.out.println("Next Date: " + day + "-" + month + "-" + year);
    }
}