package com.expensetracker.dao;

import com.expensetracker.model.Expense;
import com.expensetracker.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseDAO {

    // 1. Add a new expense to the database
    public void addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (expense_date, category, amount) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, expense.getDate());
            pstmt.setString(2, expense.getCategory());
            pstmt.setDouble(3, expense.getAmount());
            
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Error saving to database: " + e.getMessage());
        }
    }

    // 2. Retrieve all expenses
    public List<Expense> getAllExpenses() {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                expenses.add(new Expense(
                    rs.getInt("id"),
                    rs.getString("expense_date"),
                    rs.getString("category"),
                    rs.getDouble("amount")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching expenses: " + e.getMessage());
        }
        return expenses;
    }

    // 3. Search by category
    public List<Expense> getExpensesByCategory(String category) {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses WHERE category = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, category.toLowerCase());
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                expenses.add(new Expense(
                    rs.getInt("id"),
                    rs.getString("expense_date"),
                    rs.getString("category"),
                    rs.getDouble("amount")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error searching categories: " + e.getMessage());
        }
        return expenses;
    }

    // 4. Get Summary for HashMap (Point 4 on your resume)
    public Map<String, Double> getCategorySummary() {
        Map<String, Double> summary = new HashMap<>();
        // We let MySQL do the heavy lifting of calculating the sums
        String sql = "SELECT category, SUM(amount) as total FROM expenses GROUP BY category";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                summary.put(rs.getString("category"), rs.getDouble("total"));
            }
        } catch (SQLException e) {
            System.out.println("Error generating summary: " + e.getMessage());
        }
        return summary;
    }
}