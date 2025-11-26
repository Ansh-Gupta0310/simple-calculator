package com.example;

import java.util.Scanner;

public class App {
    
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        App calculator = new App();
        System.out.println("Simple Calculator CLI");
        System.out.println("---------------------");
        
        if (args.length > 0 && args[0].equals("test")) {
            System.out.println("Running in test mode (no user input)");
            System.out.println("2 + 2 = " + calculator.add(2, 2));
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();
        System.out.println("Enter second number:");
        int num2 = scanner.nextInt();
        
        System.out.println("Sum: " + calculator.add(num1, num2));
        System.out.println("Difference: " + calculator.subtract(num1, num2));
        scanner.close();
    }
}