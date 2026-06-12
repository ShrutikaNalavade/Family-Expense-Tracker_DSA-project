package service;

import mode1.*;
import java.util.*;

public class ExpenseService {
    private final List<Expense> expenses = new ArrayList<>();
    private final Map<String, Queue<String>> userAlerts = new HashMap<>();
    private final Map<String, Map<String, Double>> debtGraph = new HashMap<>();
    private double totalFamilyIncome = 0;

    public void addExpense(String username, String category, double amount, 
                         String dateStr, LocalDate date, String splitWith) {
        expenses.add(new Expense(username, category, amount, dateStr, date));
        
        if (!splitWith.equalsIgnoreCase("none")) {
            splitExpense(username, splitWith, amount, category, dateStr, date);
        }
    }

    private void splitExpense(String payer, String participants, double amount, 
                            String category, String dateStr, LocalDate date) {
        String[] members = participants.split(",");
        int totalParticipants = members.length + 1;
        double share = amount / totalParticipants;
        
        for (String member : members) {
            member = member.trim();
            if (!familyMembers.containsKey(member)) continue;
            
            debtGraph.get(member).merge(payer, share, Double::sum);
            expenses.add(new Expense(member, category + " (shared)", share, dateStr, date));
            
            Queue<String> alerts = userAlerts.getOrDefault(member, new LinkedList<>());
            alerts.add("⚡ You owe " + payer + " ₹" + String.format("%.2f", share) + " for " + category);
            userAlerts.put(member, alerts);
        }
    }

    // Other expense-related methods...
}