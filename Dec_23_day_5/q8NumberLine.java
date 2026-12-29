/*
8. Number Line Longest Consecutive Run Spotter
Scenario
Race coordinator Vikram receives mixed finish-badge numbers ([100, 4, 200, 1, 3, 2]) and looks for the length of the longest consecutive whole-number run (here 1, 2, 3, 4 gives length 4).
Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates) to print the longest run length.
1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
2. Output: Print longest consecutive whole-number sequence length.
Problem Requirement
Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
Sample Input


Badge Numbers: [100, 4, 200, 1, 3, 2]
Sample Output


Longest Consecutive Run Length: 4 */
package Dec_23_day_5;

import java.util.Arrays;

public class q8NumberLine {
    public static void main(String[] args) {

        int[] a = {100, 4, 200, 1, 3, 2};

        // Step 1: Sort the array
        Arrays.sort(a);

        int count = 1;
        int max = 1;

        // Step 2: Check consecutive numbers
        for (int i = 1; i < a.length; i++) {

            // Ignore duplicate numbers
            if (a[i] == a[i-1]) {
                continue;
            }

            // Check if consecutive
            if (a[i] == a[i-1] + 1) {
                count++;
            }

            // Otherwise start a new streak
            else {
                count = 1;
            }

            // Update longest streak
            if (count > max) {
                max = count;
            }
        }

        System.out.println("Longest Consecutive Run Length: " + max);
    }
}
