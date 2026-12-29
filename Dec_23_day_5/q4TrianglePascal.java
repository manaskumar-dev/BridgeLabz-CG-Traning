/*
4. Number Triangle Pascal Rows Builder (5 Rows)
Scenario
Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is [1], Row 2 is [1, 1], Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
Construct all 5 rows neatly and display each row.
1. Outer Edges: Every row starts and ends with 1.
2. Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
Problem Requirement
Generate and print the first 5 rows of Pascal's number triangle.
Sample Input


Rows: 5
Sample Output


1
1 1
1 2 1
1 3 3 1
1 4 6 4 1 */
package Dec_23_day_5;

public class q4TrianglePascal {
    public static void main(String[] args) {

        int n = 5;
        int[][] a = new int[n][n];

        // Build Pascal triangle
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {

                // First and last element is always 1
                if (j == 0 || j == i) {
                    a[i][j] = 1;
                }

                // Inner elements = sum of above two
                else {
                    a[i][j] = a[i-1][j-1] + a[i-1][j];
                }

                System.out.print(a[i][j] + " ");
            }

            // Move to next line
            System.out.println();
        }
    }
}