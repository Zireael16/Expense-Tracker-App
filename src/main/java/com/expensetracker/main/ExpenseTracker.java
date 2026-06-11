package com.expensetracker.main;

import com.expensetracker.controller.ExpenseController;

public class ExpenseTracker {
    public static void main(String[] args) {
        
        // 1. Instantiate the controller
        ExpenseController controller = new ExpenseController();
        
        // 2. Hand over control of the application
        controller.start();
        
    }
}