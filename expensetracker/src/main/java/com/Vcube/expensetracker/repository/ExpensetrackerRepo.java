package com.Vcube.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Vcube.expensetracker.model.ExpenseTracker;
import java.util.List;

@Repository

public interface ExpensetrackerRepo extends JpaRepository<ExpenseTracker, Long>{
	
	public abstract List<ExpenseTracker> findByCategory(String category);

}
 