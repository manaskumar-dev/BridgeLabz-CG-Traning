ques 1 18 dec -Annual Personal Income Tax Progressive Slab Calculator
Scenario
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
Cess: Add 4% cess on the computed base tax.
Report: Print base tax, cess, total tax, and net take-home income.
Problem Requirement
Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
Sample Input
Annual Taxable Income: Rs 1400000.00
Sample Output
Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00
explain me the ques

my sol - 

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Annual Taxable Income: Rs ");
        double income = sc.nextDouble();

        double baseTax = 0;

        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }

        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.10;
        }

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;

        System.out.println("Base Tax       : Rs "+ baseTax);
        System.out.println("Cess (4%%)      : Rs "+ cess);
        System.out.println("Total Tax      : Rs "+ totalTax);
        System.out.println("Net Take-Home  : Rs "+ netIncome);

    }
}

ques 2 18 dec -Freight Cargo Multi-Zone Distance and Hazard Tariff
Scenario
At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
Problem Requirement
Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
Sample Input
Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
Sample Output
Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00



my sol - 


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Is the cargo hazardous (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is priority overnight service selected (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid Zone");
            sc.close();
            return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge  : Rs+ baseCharge);
        System.out.println("Heavy Fee (10%%)   : Rs+ heavyFee);
        System.out.println("Hazard Escort Fee : Rs +hazardFee);
        System.out.println("Priority Total    : Rs +total);

        sc.close();
    }
}

Q3 – 18 December 2026 – Calendar Next-Day Date Rollover Calculator
Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year.

The program must correctly handle:
- 31-day months.
- 30-day months.
- February with 28 days or 29 days during a leap year.
- December 31 rolling over to January 1 of the next year.
Problem Requirement
Calculate the exact next calendar date based on the given day, month, and year.
- Month Length Rule: Handle 31-day months, 30-day months, and leap-year February.
- Leap Year: February has 29 days in a leap year and 28 days otherwise.
- Year Rollover: December 31 moves to January 1 of the following year.

my sol- 

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int days = 0;

        if (month == 1 || month == 3 || month == 5 || month == 7 ||
            month == 8 || month == 10 || month == 12) {
            days = 31;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        } else if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            } else {
                days = 28;
            }
        } else {
            System.out.println("Invalid month");
            sc.close();
            return;
        }

        if (day < 1 || day > days) {
            System.out.println("Invalid date");
            sc.close();
            return;
        }

        if (day < days) {
            day++;
        } else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d", day, month, year);

        sc.close();
    }
}

Q4 – 18 December 2026 – Clock Angle Between Hour and Minute Hands
Scenario
At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).

The minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute.

Calculate and display the smaller angle between the two clock hands.

Hand Positions:
- Hour Angle = (Hour % 12) × 30 + Minute × 0.5
- Minute Angle = Minute × 6
Smaller Angle:
- Calculate the absolute difference between both angles.
- If the difference is greater than 180 degrees, subtract it from 360.
Problem Requirement
Compute the smaller angle (between 0 and 180 degrees) between the hour and minute hands for a given hour and minute.

my sol - 

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take time input in H:MM format
        System.out.print("Enter Time (H:MM): ");
        String[] time = sc.next().split(":");

        // Extract hour and minute from the input
        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);

        // Calculate the hour hand angle
        // Hour hand moves 30 degrees per hour and 0.5 degrees per minute
        double hourAngle = (hour % 12) * 30 + minute * 0.5;

        // Calculate the minute hand angle
        // Minute hand moves 6 degrees per minute
        double minuteAngle = minute * 6;

        // Calculate the absolute difference between both hand angles
        double smallerAngle = Math.abs(hourAngle - minuteAngle);

        // If the angle is greater than 180, subtract it from 360
        // to get the smaller angle
        if (smallerAngle > 180) {
            smallerAngle = 360 - smallerAngle;
        }

        // Display the smaller angle with one decimal place
        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                hour, minute, smallerAngle);

        sc.close();
    }
}


ques 5 19 dec - 5. Three-Factor Loan Approval Risk Tier Screener
Scenario
At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
Verdict: Print full decision label.
Problem Requirement
Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
Sample Input
Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
Sample Output
Loan Decision: Approved (Prime 9.0%)

my sol - 
import java.util.*;
public class fifth{
    public static void main(String[] args){
        int score = 780;
        double income = 900000;
        double debt = 32;

        String decision;
        if (score < 600) {
        decision = "Rejected";
        }
         else if (score >= 750 && debt <= 40) {
         decision = "Approved (Prime 9.0%)";
        }
        else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
        decision = "Approved (Standard 11.5%)";
        }
        else {
         decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
    }
}

Q6 – 19 December 2026 – Hotel Room Tariff With Season, Weekend & Breakfast Rules
Scenario
At LakeView Resort, different room types have different nightly base rates:
- Standard ('S') = ₹2,500
- Deluxe ('D') = ₹4,000
- Suite ('U') = ₹7,000
Additional charges:
- Peak season adds 25% to the base room rate.
- Weekend stay adds ₹500 per night.
- Breakfast adds ₹350 per night.
Calculate the total bill for the given number of nights.
Problem Requirement
Calculate the total hotel charges based on room type, peak season, weekend stay, and breakfast selection.

my sol - 

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Initialize scanner for user input
        Scanner sc = new Scanner(System.in);

        // Take room type as user input
        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        // Take number of nights
        System.out.print("Enter the number of nights: ");
        int nights = sc.nextInt();

        // Take peak season input
        System.out.print("Peak Season (Yes/No): ");
        String peak = sc.next();

        // Convert Yes/No into boolean
        boolean peakseason = peak.equalsIgnoreCase("yes");

        // Take weekend input
        System.out.print("Weekend Stay (Yes/No): ");
        String weekend = sc.next();

        boolean weekendstay = weekend.equalsIgnoreCase("yes");

        // Take breakfast input
        System.out.print("Breakfast Included (Yes/No): ");
        String breakfast = sc.next();

        boolean breakfastinclude = breakfast.equalsIgnoreCase("yes");

        // Initialize base charge
        double basecharge = 0;

        // Check room type and assign base charge
        if (room == 'S') {
            basecharge = 2500;
        }
        else if (room == 'D') {
            basecharge = 4000;
        }
        else if (room == 'U') {
            basecharge = 7000;
        }
        else {
            System.out.println("Invalid Room Type");
            sc.close();
            return;
        }

        // Initialize nightly charge with base charge
        double nightlycharge = basecharge;

        // Apply 25% extra charge during peak season
        if (peakseason) {
            nightlycharge *= 1.25;
        }

        // Add weekend fee of Rs 500 per night
        if (weekendstay) {
            nightlycharge += 500;
        }

        // Add breakfast fee of Rs 350 per night
        if (breakfastinclude) {
            nightlycharge += 350;
        }

        // Calculate total charge for all nights
        double totalcharge = nightlycharge * nights;

        // Display nightly rate and total bill
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlycharge);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalcharge);

        sc.close();
    }
}
Q7 – 19 December 2026 – Quadratic Equation Roots Nature and Value Finder
Scenario
At an engineering institute, tutor Kabir checks quadratic equations of the form:
\[
ax^2+bx+c=0
\]

The program calculates the discriminant to determine the nature of the roots.

The discriminant tells us whether the equation has:
- Two distinct real roots (D > 0).
- One repeated real root (D = 0).
- No real roots (D < 0).
Problem Requirement
- Calculate discriminant using the formula \(D=b^2-4ac\).
- Check whether a is zero. If yes, it is not a quadratic equation.
- If D > 0, calculate two real roots.
- If D = 0, calculate one repeated root.
- If D < 0, print Complex (No Real Roots).
- Display root values up to two decimal places.

my sol - 

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take user input for coefficients a, b and c
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        // Check if value of a is 0 or not
        // If yes, quadratic equation cannot be formed
        if (a == 0) {
            System.out.println("Not a quadratic equation");
            return;
        }

        // Calculate discriminant using the formula b*b - 4*a*c
        double d = (b * b) - (4 * a * c);

        // Check if discriminant has two roots, one repeating root or no real roots
        if (d > 0) {

            // If two roots exist, calculate both using the given formula
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);

        }
        else if (d == 0) {

            // If one repeated root exists, calculate it using the formula
            double root = -b / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: One Repeated Root | Root: %.2f%n", d, root);

        }
        else {

            // If discriminant is negative, no real roots exist
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);

        }

        sc.close();
    }
}


Q8 – 19 December 2026 – Warehouse Four-Corner Overlap Rectangle Checker
Scenario
At MegaBay Storage, floor planner Sanjay checks whether two rectangular storage zones overlap on a warehouse floor.

Each rectangle is defined using two coordinates:
- Bottom-left coordinate (x1, y1)
- Top-right coordinate (x2, y2)
The program needs to check whether the two rectangles overlap and calculate the overlapping area if they do.
Problem Requirement
- Calculate overlapping width using min(x2, x4) - max(x1, x3).
- Calculate overlapping height using min(y2, y4) - max(y1, y3).
- If both width and height are greater than zero, overlap exists.
- Calculate overlapping area using width × height.
my sol - 

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take user input for Zone 1 coordinates
        // It can be done using arrays also, but then we have to track array indexes
        System.out.println("Enter the values of Zone 1: ");

        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        // Take user input for Zone 2 coordinates
        System.out.println("Enter the values of Zone 2: ");

        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        // Calculate overlapping width and height using the given formula
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        // Check if overlap exists by checking width > 0 and height > 0
        if (width > 0 && height > 0) {

            // Calculate overlapping area using width * height
            int area = width * height;

            System.out.printf("Zones Overlap: Yes | Overlap Area: %d sq.m%n", area);

        }
        else {
            System.out.println("Zones Overlap: No");
        }



        sc.close();
    }
}
Day 3 – Java Programming
Date: 21 December 2026
Question 9: Smart Thermostat Seasonal Energy Mode Selector
Scenario:

At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' = Summer, 'W' = Winter) and current room temperature in Celsius.

Summer:
- Above 28°C → High Cool
- 23°C–28°C → Eco Cool
- Below 23°C → Fan Only
Winter:
- Below 16°C → High Heat
- 16°C–22°C → Eco Heat
- Above 22°C → Fan Only
Determine the active mode for Summer at 26°C and display the recommended target temperature.

Problem Requirements:
1. Season Choice: Branch cleanly on 'S' (Summer) vs 'W' (Winter).
2. Temperature Thresholds: Apply the matching cooling/heating temperature ranges.
3. Display the active thermostat mode.
my sol -

package Day3;

import java.util.*;

public class mode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char s = Character.toUpperCase(sc.next().charAt(0));
        int t = sc.nextInt();

        String ans;

        if (s == 'S') {
            if (t > 28) {
                ans = "High Cool";
            } else if (t >= 23) {
                ans = "Eco Cool";
            } else {
                ans = "Fan Only";
            }

            System.out.println("Season: Summer | Temp: " + t + " C -> Mode: " + ans);
        }
        else if (s == 'W') {
            if (t < 16) {
                ans = "High Heat";
            } else if (t <= 22) {
                ans = "Eco Heat";
            } else {
                ans = "Fan Only";
            }

            System.out.println("Season: Winter | Temp: " + t + " C -> Mode: " + ans);
        }
        else {
            System.out.println("Invalid Season");
        }
    }
}


Day 3 – Java Programming
Date: 21 December 2026
Question 10: Combined Access Rights Checker (View, Edit, Delete)
Scenario:

At ArchiveVault, compact numeric permission masks encode three rights inside a single number:
- 1 = View
- 2 = Edit
- 4 = Delete
For example, permission code 5 combines View (1) and Delete (4).

Test the permission code against each right independently using paired number-flag checks and print Yes/No beside each right.

Problem Requirements:
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
3. Decode numeric permission flags using paired number-flag checks.

my sol - 

package Day3;

import java.util.*;

public class accessrightschecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        String view = "No";
        String edit = "No";
        String delete = "No";

        if (code >= 4) {
            delete = "Yes";
            code = code - 4;
        }

        if (code >= 2) {
            edit = "Yes";
            code = code - 2;
        }

        if (code >= 1) {
            view = "Yes";
            code = code - 1;
        }

        System.out.println("Code 5 -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }
}

Day 3 – Java Programming
Date: 21 December 2026
Question 11: University Ending Score & Honors Standing Converter
Scenario:

At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts the percentage to a 10-point score (percentage / 10.0), and checks honors:
- Score >= 8.5 earns First Division with Distinction, only if every single subject mark is >= 50.
- Score >= 6.0 earns First Division.
- Score >= 4.0 earns Pass.
- Below 4.0 (or any subject mark below 40) earns Fail.
Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.

Problem Requirements:
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires a 10-point score >= 8.5 AND every subject >= 50.
3. Convert 3 subject marks to percentage, 10-point score, and academic standing while obeying subject floors.

my sol - 

package Day3;

import java.util.*;

public class score {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double avg = (a + b + c) / 3.0;
        double cgpa = avg / 10;

        String result;

        if (a < 40 || b < 40 || c < 40) {
            result = "Fail";
        }
        else if (cgpa >= 8.5 && a >= 50 && b >= 50 && c >= 50) {
            result = "First Division with Distinction";
        }
        else if (cgpa >= 6) {
            result = "First Division";
        }
        else if (cgpa >= 4) {
            result = "Pass";
        }
        else {
            result = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s", avg, cgpa, result);
    }
}

Day 3 – Java Programming
Date: 21 December 2026
Question 12: Water Supply Meter Tiered Commercial Bill
Scenario:

CityWater bills shops according to their water consumption in kiloliters (kL):
- 0–20 kL → ₹15 per kL
- 21–50 kL → ₹28 per kL
- Above 50 kL → ₹42 per kL
Shops using under 15 kL receive a ₹100 conservation rebate, while shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.

Calculate the water bill for a restaurant consuming 65 kL for the current month.

Problem Requirements:
1. Progressive Slabs: First 20 kL at ₹15, next 30 kL at ₹28, and remaining consumption at ₹42.
2. Rebate: Consumption below 15 kL receives a ₹100 deduction.
3. Levy: Consumption above 60 kL attracts a 12% levy on the usage charge.
4. Calculate and display the usage charge, levy, and final bill.
my sol - 

package Day3;

import java.util.*;

public class water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        double bill = a <= 20 ? a * 15 :
                      a <= 50 ? 20 * 15 + (a - 20) * 28 :
                      20 * 15 + 30 * 28 + (a - 50) * 42;

        double levy = 0;

        if (a < 15) {
            bill = bill - 100;
        }
        else if (a > 60) {
            levy = bill * 0.12;
        }

        double total = bill + levy;

        System.out.println("Usage Charge: Rs " + bill + " | Levy (12%): Rs " + levy + " | Total: Rs " + total);
    }
}

Day 4 /*13. Exact Change Coin & Note Minimum Breakdown
Scenario
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
1. Change Owed: Paid amount minus ticket fare.
2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
Problem Requirement
Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
Sample Input


Paid: Rs 2000 | Ticket Fare: Rs 637
Sample Output


Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1


what can be the easiest approach */
/*
13. Exact Change Coin & Note Minimum Breakdown

Scenario:
Calculate the change owed when a passenger pays Rs 2000
for a ticket costing Rs 637.

Approach:
1. Subtract ticket fare from paid amount.
2. Store denominations in descending order.
3. Divide change by each denomination to get the count.
4. Use modulus to calculate the remaining amount.
5. Print the denomination and its count.
*/

public class Change {
    public static void main(String[] args) {

        int paid = 2000;
        int fare = 637;
        int change = paid - fare;

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int i = 0; i < notes.length; i++) {

            int count = change / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " | ");
            }

            change = change % notes[i];
        }
    }
}
Day 4 , ques 14
/*14. Train Arrival 24-Hour Time Addition With Day Wrap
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

my sol - 
package Day4;

import java.util.Scanner;

public class fooddeliverypriority {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String express = sc.next();
        String hotFood = sc.next();
        String vip = sc.next();
        int distance = sc.nextInt();

        int score = 0;
        String tier;

        if (express.equalsIgnoreCase("yes")) {
            score += 30;
        }

        if (hotFood.equalsIgnoreCase("yes")) {
            score += 20;
        }

        if (vip.equalsIgnoreCase("yes")) {
            score += 40;
        }

        if (distance > 10) {
            score += 10;
        }

        if (score >= 80) {
            tier = "Tier-1 High Priority";
        } else if (score >= 40) {
            tier = "Tier-2 Medium Priority";
        } else {
            tier = "Tier-3 Normal Priority";
        }

        System.out.println("Priority Score: " + score);
        System.out.println("Tier: " + tier);

        sc.close();
    }
}
Day 4 ques 15 
/*
14. Food Delivery Priority Score Assigner

Scenario:
At QuickBite Delivery, the supervisor calculates a priority
score for every order before assigning a delivery partner.

The priority score is calculated using the following rules:

1. Express delivery adds 30 points.
2. Hot food adds 20 points.
3. VIP customer adds 40 points.
4. Delivery distance over 10 km adds 10 points.

Based on the total priority score, assign a delivery category:

- Score >= 80: "Tier-1 High Priority"
- Score >= 40: "Tier-2 Medium Priority"
- Score < 40: "Tier-3 Normal Priority"

Problem Requirement:
Calculate the total priority score based on the order
details and display the corresponding priority category.

Sample Input:
Express: Yes
Hot Food: Yes
VIP Customer: Yes
Distance: 15 km

Sample Output:
Priority Score: 100 | Tier: Tier-1 High Priority
*/
my sol -
package Day4;

import java.util.Scanner;

public class fooddeliverypriority {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Express (Yes/No): ");
        String express = sc.next();

        System.out.print("Hot Food (Yes/No): ");
        String hotFood = sc.next();

        System.out.print("VIP Customer (Yes/No): ");
        String vip = sc.next();

        System.out.print("Distance: ");
        int distance = sc.nextInt();

        int score = 0;
        String tier;

        if (express.equalsIgnoreCase("yes")) {
            score = score + 30;
        }

        if (hotFood.equalsIgnoreCase("yes")) {
            score = score + 20;
        }

        if (vip.equalsIgnoreCase("yes")) {
            score = score + 40;
        }

        if (distance > 10) {
            score = score + 10;
        }

        if (score >= 80) {
            tier = "Tier-1 High Priority";
        } else if (score >= 40) {
            tier = "Tier-2 Medium Priority";
        } else {
            tier = "Tier-3 Normal Priority";
        }

        System.out.println("Priority Score: " + score);
        System.out.println("Tier: " + tier);

        sc.close();
    }
}

Day 5 - 
ques /*
16. Grid 90-Degree Clockwise Floor Plan Rotator

Scenario:
Architect Diya wants to rotate a square floor-plan grid by
exactly 90 degrees clockwise.

Given a 3 x 3 grid, rotate it clockwise without creating
another matrix.

Two-Step Rotation:
1. Transpose the matrix by swapping rows and columns
   across the main diagonal.
2. Reverse each row from left to right.

Problem Requirement:
Rotate a 3 x 3 square grid 90 degrees clockwise in place
and print all the rotated rows.

Sample Input:
Original Grid:
1 2 3
4 5 6
7 8 9

Sample Output:
Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
*/

my sol-


public class clockwisefloorplanrotator {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Step 1: Transpose the matrix
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {

                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for (int i = 0; i < 3; i++) {

            int temp = arr[i][0];
            arr[i][0] = arr[i][2];
            arr[i][2] = temp;
        }

        // Step 3: Print rotated matrix
        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
Day 5 
ques 17 -
/* Terrain Map Saddle-Point Lookout Spotter

Scenario:
Hiker Arjun searches a 3 x 3 elevation grid for a
special lookout point called a Saddle Point.

A Saddle Point is an element that is:
1. The minimum value in its own row.
2. The maximum value in its own column.

Problem Requirement:
Find the saddle point in a 3 x 3 grid using loops.
Print the saddle point value along with its row and
column position using 1-based indexing.

If no saddle point exists, print "No Saddle Point Found".

Sample Input:
Grid:
3  7  8
9  11 13
15 16 17

Sample Output:
Saddle Point: 15 at (Row 3, Col 1)
*/
my sol-
package Day5;

public class terrainmapspotter {
    public static void main(String[] args) {

        int[][] grid = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        boolean found = false;

        for (int i = 0; i < 3; i++) {

            int min = grid[i][0];
            int col = 0;

            // Find minimum in the row
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] < min) {
                    min = grid[i][j];
                    col = j;
                }
            }

            // Check maximum in the column
            boolean isMax = true;

            for (int j = 0; j < 3; j++) {
                if (grid[j][col] > min) {
                    isMax = false;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + min
                        + " at (Row " + (i + 1)
                        + ", Col " + (col + 1) + ")");
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No Saddle Point Found");
        }
    }
}

Day 5 
ques 18 -
/*
Number Triangle Pascal Rows Builder (5 Rows)

Scenario:
Math teacher Anita wants to generate the first 5 rows
of Pascal's Triangle.

In Pascal's Triangle, every row starts and ends with 1.
Each inner element is the sum of the two elements
directly above it in the previous row.

Rules:
1. The first and last element of every row is 1.
2. Every middle element is calculated as:
   triangle[r][c] = triangle[r-1][c-1] + triangle[r-1][c]

Problem Requirement:
Generate and print the first 5 rows of Pascal's Triangle
using a two-dimensional array and nested loops.

Sample Input:
Rows: 5

Sample Output:
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
*/

my sol - 
package Day5;

public class pascalrowbuilder {
    public static void main(String[] args) {

        int rows = 5;
        int[][] arr = new int[rows][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    arr[i][j] = 1;
                } else {
                    arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
                }

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}



