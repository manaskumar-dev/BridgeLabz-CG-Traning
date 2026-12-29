/*
11. Bank Deposit Batch Multi-Rule Filter With Early Abort
Scenario
Auditor Rekha checks a deposit log ([500, 0, 1200, 99999, 300], where 0 = canceled slip to skip and 99999 = emergency freeze code). Skip canceled 0 slips cleanly, and halt the entire audit immediately if emergency code 99999 shows up.
Print every counted slip, skipped canceled slips, freeze warning, and total valid cash audited before the freeze.
1. Canceled Skip: Skip 0 entries cleanly.
2. Emergency Halt: Stop processing completely upon seeing 99999.
Problem Requirement
Process deposit amounts while skipping 0 entries and aborting completely on sentinel 99999.
Sample Input


Deposits (Rs): [500, 0, 1200, 99999, 300]
Sample Output



Skipped canceled slip
Emergency freeze triggered!
Audited Valid Total: Rs 1700 */
package Dec_24_day_6;

public class q11BankDeposit {
    public static void main(String[] args) {

        int[] a = {500, 0, 1200, 99999, 300};

        int total = 0;

        for (int i = 0; i < a.length; i++) {

            // Skip canceled deposit
            if (a[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            // Stop if emergency code appears
            if (a[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            // Add valid deposit
            System.out.println("Counted slip: Rs " + a[i]);
            total = total + a[i];
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}
