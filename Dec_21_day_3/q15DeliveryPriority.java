/*
15. Parcel Delivery Priority Lane Score Assigner
Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.
Sample Input


Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
Sample Output



Priority Score: 90 | Tier: Tier-1 Urgent */
package Dec_21_day_3;

import java.util.Scanner;

public class q15DeliveryPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        String fragile = sc.next();
        String perishable = sc.next();
        String express = sc.next();
        int distance = sc.nextInt();

        int score = 0;
        String tier;

        // Adding fragile points
        if (fragile.equalsIgnoreCase("Yes")) {
            score = score + 40;
        }

        // Adding perishable points
        if (perishable.equalsIgnoreCase("Yes")) {
            score = score + 50;
        }

        // Adding express points
        if (express.equalsIgnoreCase("Yes")) {
            score = score + 30;
        }

        // Adding distance points
        if (distance > 200) {
            score = score + 20;
        }

        // Checking priority tier
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        // Printing result
        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}
