package com.expensetracker.controller;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ExpenseController {
    
    // The controller owns the DAO and the Scanner
    private ExpenseDAO dao;
    private Scanner scanner;

    public ExpenseController() {
        this.dao = new ExpenseDAO();
        this.scanner = new Scanner(System.in);
    }

    // This method handles the actual flow of the application
    public void start() {
        System.out.println("--- MySQL Integrated Expense Tracker ---");

        while (true) {
            System.out.println("\n1. Display all expenses");
            System.out.println("2. Enter a new expense");
            System.out.println("3. Search expenses by category");
            System.out.println("4. View category summary (Aggregation)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int ch = 0;
            try {
                ch = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a number.");
                scanner.nextLine(); 
                continue;
            }

            switch (ch) {
                case 1: {
                    List<Expense> expenses = dao.getAllExpenses();
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded in the database yet.");
                        break;
                    }
                    System.out.println("------------------------------------------------------------------");
                    for (Expense expense : expenses) {
                        System.out.println(expense.toString());
                    }
                    break;
                }

                case 2: {
                    try {
                        System.out.print("Enter the date (e.g., DD/MM/YYYY): ");
                        String date = scanner.nextLine();

                        System.out.print("Enter the category: ");
                        String category = scanner.nextLine();

                        System.out.print("Enter the expense amount: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();

                        Expense newExpense = new Expense(date, category, amount);
                        dao.addExpense(newExpense);
                        System.out.println("Success: Expense saved to MySQL Database.");
                        
                    } catch (IllegalArgumentException e) {
                        System.out.println("Validation Error: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Validation Error: Amount must be a valid number.");
                        scanner.nextLine();
                    }
                    break;
                }

                case 3: { 
                    System.out.print("Enter category to search: ");
                    String searchCategory = scanner.nextLine().trim();
                    
                    List<Expense> results = dao.getExpensesByCategory(searchCategory);
                    if (results.isEmpty()) {
                        System.out.println("No expenses found for category: " + searchCategory);
                    } else {
                        System.out.println("------------------------------------------------------------------");
                        for (Expense expense : results) {
                            System.out.println(expense.toString());
                        }
                    }
                    break;
                }

                case 4: { 
                    Map<String, Double> summary = dao.getCategorySummary();
                    if (summary.isEmpty()) {
                        System.out.println("No data to summarize.");
                        break;
                    }
                    System.out.println("\n--- Expense Summary by Category ---");
                    for (Map.Entry<String, Double> entry : summary.entrySet()) {
                        System.out.printf("%-20s: Rs. %,.2f%n", entry.getKey().toUpperCase(), entry.getValue());
                    }
                    break;
                }

                case 5: {
                    System.out.println("Disconnecting from database. Goodbye!");
                    scanner.close();
                    System.exit(0);
                }
                
                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
        }
    }
}