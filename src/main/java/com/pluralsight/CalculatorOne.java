package com.pluralsight;

import java.util.Scanner;

public class CalculatorOne { //Mortgage Calculator
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        double m;
        double totalInterest;

        System.out.println("What's your principal?");
        double p = Double.parseDouble(scanner.nextLine());
        System.out.println("What's your interest rate?");
        double interest = Double.parseDouble(scanner.nextLine());
        double r = interest * .0100;
        System.out.println("What's your loan length");
        int y = Integer.parseInt(scanner.nextLine());
        int n = 12 * y;
        double i = r / 12;
        m = p * (i * Math.pow(1 + i, n) / ( Math.pow(1 + i, n) - 1));
        totalInterest = (m * n) - p;

        System.out.printf("Monthly payment will be %.2f", m);
        System.out.printf("\n");
        System.out.printf("Total interest will be %.2f", totalInterest);


    }
}
