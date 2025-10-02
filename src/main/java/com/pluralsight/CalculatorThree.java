package com.pluralsight;

import java.util.Scanner;

public class CalculatorThree {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        double a;
        System.out.println("monthly payout:");
        double R = Double.parseDouble(scanner.nextLine());
        System.out.println("expected interest rate:");
        double interestRate = Double.parseDouble(scanner.nextLine());
        double i = (interestRate * .0100) / 12;
        System.out.println("years to pay out:");
        int years = Integer.parseInt(scanner.nextLine()); //make n for now for test case
        int n = years * 12;

        a = R * (Math.pow(1 + i, n) - 1) / (i * Math.pow(1 + i, n));
        System.out.printf("%.2f", a);

    }
}
