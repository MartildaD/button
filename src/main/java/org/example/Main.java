package org.example;

import button.ButtonDevice;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ButtonDevice device = new ButtonDevice();

        while (true) {
            System.out.println("Current: " + device.getState());
            System.out.println("1. Press Button");
            System.out.println("2. Exit");
            System.out.print("Choose: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    device.press();
                    break;
                case 2:
                    return;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}


