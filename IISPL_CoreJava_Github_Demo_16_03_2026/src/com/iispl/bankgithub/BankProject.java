package com.iispl.bankgithub;

public class BankProject {

    static double balance = 1000;

    public static void main(String[] args) {

        System.out.println("Welcome to Banking System");

        deposit(500);
        withdraw(200);
        checkBalance();
    }

    static void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    static void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    static void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}


