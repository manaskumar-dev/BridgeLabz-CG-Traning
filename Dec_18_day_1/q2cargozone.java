/*
2. Freight Cargo Multi-Zone Distance and Hazard Tariff
Scenario
At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
Problem Requirement
Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
Sample Input

Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
Sample Output

Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00
 */
import java.util.Scanner;

public class q2cargozone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        char zone = sc.next().charAt(0);
        int weight = sc.nextInt();
        String haz = sc.next();
        String priority = sc.next();

        double rate = 0, heavy = 0, hazard = 0;

        // Finding rate based on zone
        if (zone == 'N') rate = 12;
        else if (zone == 'S') rate = 15;
        else if (zone == 'E') rate = 18;
        else if (zone == 'W') rate = 14;

        // Calculating base charge
        double base = weight * rate;

        // Adding extra charge if weight is above 50 kg
        if (weight > 50)
            heavy = base * 0.10;

        // Adding charge for hazardous cargo
        if (haz.equalsIgnoreCase("Yes"))
            hazard = 500;

        // Adding all charges
        double total = base + heavy + hazard;

        // Increasing total for priority delivery
        if (priority.equalsIgnoreCase("Yes"))
            total = total * 1.25;

        // Printing final charges
        System.out.println("Zone Base Charge  : Rs " + base);
        System.out.println("Heavy Fee (10%)   : Rs " + heavy);
        System.out.println("Hazard Escort Fee : Rs " + hazard);
        System.out.println("Priority Total    : Rs " + total);
    }
}