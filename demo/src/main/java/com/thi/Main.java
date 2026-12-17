
package com.thi;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Computer> computers = new ArrayList<>();

        System.out.print("Enter number of computers: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nComputer " + (i + 1));

            Computer computer = new Computer();

            System.out.print("Enter ID: ");
            int number = sc.nextInt();
            computer.setNumber(number);
            sc.nextLine();

            System.out.print("Enter manufacturer: ");
            String manufacturer = sc.nextLine();
            computer.setManufacturer(manufacturer);

            System.out.print("Enter year: ");
            int year = sc.nextInt();

            while (year < 0) {
                System.out.print("Year cannot be negative. Enter again: ");
                year = sc.nextInt();
            }

            computer.setYear(year);

            System.out.print("Enter price: ");
            double price = sc.nextDouble();

            while (price < 0) {
                System.out.print("Price cannot be negative. Enter again: ");
                price = sc.nextDouble();
            }

            computer.setPrice(price);
            sc.nextLine();

            computers.add(computer);
        }

        System.out.println("\n========== COMPUTER LIST ==========");

        for (Computer computer : computers) {
            System.out.println("ID: " + computer.getNumber());
            System.out.println("Manufacturer: " + computer.getManufacturer());
            System.out.println("Year: " + computer.getYear());
            System.out.println("Price: " + computer.getPrice());
            System.out.println("-----------------------------------");
        }

        sc.close();
    }
}
