/*
14. Train Arrival 24-Hour Time Addition With Day Wrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
Sample Input


Departure: 22:45 | Travel Duration: 195 minutes
Sample Output


Arrival Time: 02:00 (+1 day) */
package Dec_21_day_3;

import java.util.Scanner;

public class q14TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        int hour = sc.nextInt();
        int min = sc.nextInt();
        int duration = sc.nextInt();

        // Convert everything to minutes
        int total = hour * 60 + min + duration;

        // Calculate days
        int days = total / 1440;

        // Remaining minutes
        int remaining = total % 1440;

        // Calculate arrival hour and minute
        int h = remaining / 60;
        int m = remaining % 60;

        // Printing result
        System.out.println("Arrival Time: " 
                + String.format("%02d:%02d", h, m)
                + " (+" + days + " day)");
    }
}
