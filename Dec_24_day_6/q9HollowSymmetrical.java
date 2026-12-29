/*
9. Hollow Symmetrical Diamond Star Frame Printer
Scenario
Craft fair designer Maya stencils a neat 7-row symmetrical hollow diamond using '*' edges and blank inner spaces—widening from Row 1 to Row 4, then mirroring cleanly back down to Row 7.
Print the full upper and lower halves using nested spacing and border rules.
1. Symmetry: Half-height 4 builds 7 rows total (rows 1..4 up, 3..1 down).
2. Hollow Edges: Only outer star borders print '*' while inner cells stay spaces.
Problem Requirement
Print a 7-row hollow symmetrical star diamond using nested repetitions.
Sample Input


Half Height: 4 (Total 7 rows)
Sample Output


    *
  * *
*     *
*     *
*     *
  * *
   * */
package Dec_24_day_6;

public class q9HollowSymmetrical {
    public static void main(String[] args) {

        // Spaces before the first star
        int[] outer = {4, 2, 0, 0, 0, 2, 3};

        // Spaces between two stars
        int[] inner = {0, 1, 5, 5, 5, 1, 0};

        for (int i = 0; i < 7; i++) {

            // Print outer spaces
            for (int j = 0; j < outer[i]; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            // Print hollow part
            for (int j = 0; j < inner[i]; j++) {
                System.out.print(" ");
            }

            // Print second star except first and last row
            if (i != 0 && i != 6) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
