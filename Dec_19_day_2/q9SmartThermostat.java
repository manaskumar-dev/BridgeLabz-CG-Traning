/*
9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
1. Season Choice: Branch cleanly on 'S' vs 'W'.
2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input


Season: 'S' (Summer) | Room Temp: 26 C
Sample Output



Season: Summer | Temp: 26 C -> Mode: Eco Cool */
package Dec_19_day_2;

import java.util.Scanner;

public class q9SmartThermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        char season = sc.next().charAt(0);
        int temp = sc.nextInt();

        // Checking summer season
        if (season == 'S') {

            if (temp > 28) {
                // High cooling
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: High Cool");

            } else if (temp >= 23) {
                // Eco cooling
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: Eco Cool");

            } else {
                // Fan only
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: Fan Only");
            }

        } else if (season == 'W') {
            // Checking winter season

            if (temp < 16) {
                // High heating
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: High Heat");

            } else if (temp <= 22) {
                // Eco heating
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: Eco Heat");

            } else {
                // Fan only
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: Fan Only");
            }
        }
    }
}