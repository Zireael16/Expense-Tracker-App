package com.expensetracker.model;

public class Expense {
    private int id;
    private String date;
    private String category;
    private double amount;

    // Constructor for retrieving from the Database (includes the auto-generated ID)
    public Expense(int id, String date, String category, double amount) {
        this.id = id;
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    // Constructor for creating a NEW expense (No ID yet, MySQL handles it)
    public Expense(String date, String category, double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        this.date = date;
        this.category = category.trim().toLowerCase();
        this.amount = amount;
    }

    // Getters
    public int getId() { return id; }
    public String getDate() { return date; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Date: %-12s | Category: %-15s | Rs. %,.2f", 
                id, date, category.toUpperCase(), amount);
    }
}