// Monthly Payment App 
// Grant Dresser
// 4/10/2026

import java.util.Scanner;

public class MonthlyPaymentApp {

    // method to compute monthly payment
    public static double computePayment(double loanAmt, double rate, int years) {

        double monthlyRate = (rate / 100.0) / 12; 
        int n = years * 12; 

        double numerator = loanAmt * monthlyRate * Math.pow(1 + monthlyRate, n);
        double denominator = Math.pow(1 + monthlyRate, n) - 1;

        return numerator / denominator;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Monthly Mortgage Calculator");

        System.out.print("\nEnter principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter yearly interest rate (no %): ");
        double rate = input.nextDouble();

        System.out.print("Enter number of years: ");
        int years = input.nextInt();

        double payment = computePayment(principal, rate, years);

        System.out.printf("\nThe monthly payment is: $%.2f\n", payment);

        input.close();
    }
}


// original code had a few issues including noty converting the interest rate to a month rate, using an inncorrect formula, and not converting years to months. I changed the formula to be correct by using satndard loan payment equation and made sure the values were all converted properly. 

