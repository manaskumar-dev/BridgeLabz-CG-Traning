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
explain me this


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

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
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

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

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
import java.util.*;
public class Calendar_NextDay_Date_Rollover_Calculator {
    public static void main(String[] args) {
        HashSet<Integer> thirtyOne = new HashSet<>();
        Collections.addAll(thirtyOne, 1, 3, 5, 7, 8, 10, 12);

        Scanner sc = new Scanner(System.in);
        String date = sc.nextLine();

        int day = Integer.parseInt(date.substring(0,2));
        int mon = Integer.parseInt(date.substring(3,5));
        int yer = Integer.parseInt(date.substring(6));

        if(mon == 2){
            if(yer%4!=0){
                if(day==28){
                    day = 01;
                    mon = 03;
                }else{
                    day++;
                }
            }else{
                if(day==29){
                    day = 01;
                    mon = 03;
                }else{
                    day++;
                }
            }
        }else if(thirtyOne.contains(mon)){
            if(day == 31){
                day = 1;
                mon++;
            }else{
                day++;
            }
        }else{
            if(day == 30){
                day = 1;
                mon++;
            }else{
                day++;
            }
        }
        if(mon>12){
            mon = 1;
            yer++;
        }
        System.out.print(day+"-"+mon+"-"+yer);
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


