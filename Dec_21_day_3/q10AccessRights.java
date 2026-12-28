/*
10. Combined Access Rights Checker (View, Edit, Delete)
Scenario
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input


Permission Code: 5
Sample Output


Code 5 -> View: Yes | Edit: No | Delete: Yes */
package Dec_21_day_3;

import java.util.Scanner;

public class q10AccessRights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        int code = sc.nextInt();

        String view = "No";
        String edit = "No";
        String delete = "No";

        // Checking View permission
        if ((code & 1) != 0) {
            view = "Yes";
        }

        // Checking Edit permission
        if ((code & 2) != 0) {
            edit = "Yes";
        }

        // Checking Delete permission
        if ((code & 4) != 0) {
            delete = "Yes";
        }

        // Printing result
        System.out.println("Code " + code + " -> View: " + view
                + " | Edit: " + edit
                + " | Delete: " + delete);
    }
}
