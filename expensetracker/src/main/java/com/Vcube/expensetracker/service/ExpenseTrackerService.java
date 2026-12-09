package com.Vcube.expensetracker.service;

import com.Vcube.expensetracker.model.ExpenseTracker;
import java.util.List;

public interface ExpenseTrackerService {

	// Create a Expense
	public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	
	// Read the All Expenses
	public abstract List<ExpenseTracker> getAllExpenses();
	
	// Read the Expense by ID
	public abstract ExpenseTracker getExpense(Long expenseId);
	
	// Read the Expense by category
	public abstract List<ExpenseTracker> getExpense(String category);
	
	// Update Expense
	public abstract ExpenseTracker updateExpense(ExpenseTracker expenseTracker,Long expenseId);
	
	// Delete Expense
	public abstract void deleteExpense(Long expenseId);
}
