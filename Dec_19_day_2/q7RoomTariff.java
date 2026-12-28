/*
7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
Scenario
At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
Problem Requirement
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
Sample Input


Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output


Nightly Rate : Rs 5850.003-Night Total: Rs 17550.00 */
package Dec_19_day_2;

import java.util.Scanner;

public class q7RoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double rate = 0;

        // Room rate
        if (room == 'S') {
            rate = 2500;
        } else if (room == 'D') {
            rate = 4000;
        } else if (room == 'U') {
            rate = 7000;
        }

        // Peak season
        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + rate * 0.25;
        }

        // Weekend charge
        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;
        }

        // Breakfast charge
        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        // Total bill
        double total = rate * nights;

        System.out.println("Nightly Rate : Rs " + String.format("%.2f", rate));
        System.out.println(nights + "-Night Total: Rs " + String.format("%.2f", total));
    }
}
