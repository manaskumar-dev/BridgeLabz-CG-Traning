/*
12. Water Supply Meter Tiered Commercial Bill
Scenario
CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.
Calculate the bill for a restaurant consuming 65 kL for the current month.
1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
Problem Requirement
Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
Sample Input


Usage: 65 kL
Sample Output



Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40 */
package Dec_21_day_3;

import java.util.Scanner;

public class q12WaterSupply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        int usage = sc.nextInt();

        double charge = 0;
        double levy = 0;
        double rebate = 0;

        // Calculating progressive slabs
        if (usage <= 20) {
            charge = usage * 15;

        } else if (usage <= 50) {
            charge = 20 * 15 + (usage - 20) * 28;

        } else {
            charge = 20 * 15 + 30 * 28
                     + (usage - 50) * 42;
        }

        // Checking rebate
        if (usage < 15) {
            rebate = 100;
        }

        // Checking levy
        if (usage > 60) {
            levy = charge * 0.12;
        }

        // Calculating total bill
        double total = charge + levy - rebate;

        // Printing result
        System.out.println("Usage Charge: Rs " + String.format("%.2f", charge)
                + " | Levy (12%): Rs " + String.format("%.2f", levy)
                + " | Total: Rs " + String.format("%.2f", total));
    }
}
