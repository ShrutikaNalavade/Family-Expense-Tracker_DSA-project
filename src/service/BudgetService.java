package service;

import mode1.*;
import java.util.*;

public class BudgetService {
    private final TreeMap<String, ExpenseCategory> categoryTrie = new TreeMap<>();
    private final Map<String, ExpenseCategory> expenseCategories = new HashMap<>();
    private double totalBudget = 0;
    private double distributedBudget = 0;

    public void initializeDefaultCategories() {
        String[] categories = {"Groceries", "Utilities", "Education", /*...*/};
        for (String cat : categories) {
            categoryTrie.put(cat.toLowerCase(), new ExpenseCategory(cat, 0));
        }
    }

    public boolean addCategory(String name, double limit) {
        if (distributedBudget + limit > totalBudget) return false;
        
        expenseCategories.put(name, new ExpenseCategory(name, limit));
        distributedBudget += limit;
        return true;
    }

    // Other budget-related methods...
}