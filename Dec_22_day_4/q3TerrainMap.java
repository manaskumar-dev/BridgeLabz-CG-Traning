/*
3. Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input


Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output



Saddle Point: 15 at (Row 3, Col 1) */
package Dec_22_day_4;

public class q3TerrainMap {
    public static void main(String[] args) {

        int[][] a = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        // Check every row
        for (int i = 0; i < 3; i++) {

            int min = a[i][0];
            int col = 0;

            // Find minimum element in row
            for (int j = 0; j < 3; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            // Check if minimum is maximum in its column
            boolean saddle = true;

            for (int k = 0; k < 3; k++) {
                if (a[k][col] > min) {
                    saddle = false;
                    break;
                }
            }

            // Print saddle point
            if (saddle) {
                System.out.println("Saddle Point: " + min +
                        " at (Row " + (i + 1) +
                        ", Col " + (col + 1) + ")");
            }
        }
    }
}
