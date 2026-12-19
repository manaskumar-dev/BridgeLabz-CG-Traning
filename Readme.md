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
ques 3 18 dec -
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
ques 4 18 dec - 
yet to be done---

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

