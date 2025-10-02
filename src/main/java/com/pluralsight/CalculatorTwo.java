package com.pluralsight;

import java.util.Scanner;

public class CalculatorTwo {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        final int daysPerYear = 365;
        double fv;
        double totalInterest;


        System.out.println("Deposit:");
        double P = Double.parseDouble(scanner.nextLine());
        System.out.println("Interest Rate:");
        double interest = Double.parseDouble(scanner.nextLine());
        double r = interest * .0100;
        System.out.println("Number of years:");
        int t = Integer.parseInt(scanner.nextLine());
        double numberOfDays = 365 * t;

        fv = P * Math.pow(1 + ( r / 365), (365 * t));
        totalInterest = fv - P;

        System.out.printf("Future value: %.2f", fv);
        System.out.printf("\n");
        System.out.printf("Total interest: %.2f", totalInterest);

    }
}
