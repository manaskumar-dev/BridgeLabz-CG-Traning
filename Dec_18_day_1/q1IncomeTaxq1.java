/*
Annual Personal Income Tax Progressive Slab CalculatorScenario
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.Cess: Add 4% cess on the computed base tax.Report: Print base tax, cess, total tax, and net take-home income.
Problem Requirement
Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
Sample Input

Annual Taxable Income: Rs 1400000.00
Sample Output

Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00
 */
import java.util.*;
public class q1IncomeTaxq1{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        //Taking income input
        double income = sc.nextInt(); 
        double basetax = 0;

        //calculating tax as per different tax brackets
        if(income>300000){
            basetax+= (Math.min(income,700000)-300000 )*0.05;
        }
        if(income>700000){
            basetax+=(Math.min(income,1200000)-700000)*0.10;
        }
        if(income>1200000){
            basetax+= (income-1200000)*0.15;
        }
        //calculating cess
        double cess = 0.04*basetax;
        //calculating total tax
        double totaltax = basetax+cess;
        //calculating take home Income
        double takehome = income-totaltax;

        //printing output
        System.out.println("Base Tax: Rs"+basetax);
        System.out.println("Cess (4%): Rs"+cess);
        System.out.println("Total Tax: Rs"+totaltax);
        System.out.println("Net Take-Home: Rs"+takehome);


    }
}  