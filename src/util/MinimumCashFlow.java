package util;

import mode1.Transaction;
import java.util.*;

public class MinimumCashFlow {
    private final Map<String, Map<String, Double>> graph;
    private final Map<String, Double> net = new HashMap<>();

    public MinimumCashFlow(Map<String, Map<String, Double>> graph) {
        this.graph = graph;
        calculateNet();
    }

    private void calculateNet() {
        // Reset net amounts
        net.clear();
        
        // Calculate net balance for each person
        graph.forEach((person, debts) -> {
            net.putIfAbsent(person, 0.0);
            debts.forEach((creditor, amount) -> {
                net.put(person, net.get(person) - amount);
                net.put(creditor, net.getOrDefault(creditor, 0.0) + amount);
            });
        });
    }

    public List<Transaction> settle() {
        List<Transaction> transactions = new ArrayList<>();
        
        // Create priority queues
        PriorityQueue<Map.Entry<String, Double>> debtors = new PriorityQueue<>(
            (a, b) -> Double.compare(b.getValue(), a.getValue()));
        
        PriorityQueue<Map.Entry<String, Double>> creditors = new PriorityQueue<>(
            Comparator.comparingDouble(Map.Entry::getValue));

        // Add debtors and creditors to respective queues
        net.entrySet().stream()
            .filter(e -> e.getValue() < 0)
            .forEach(debtors::offer);
            
        net.entrySet().stream()
            .filter(e -> e.getValue() > 0)
            .forEach(creditors::offer);

        // Process settlement
        while (!debtors.isEmpty() && !creditors.isEmpty()) {
            Map.Entry<String, Double> debtor = debtors.poll();
            Map.Entry<String, Double> creditor = creditors.poll();

            double amount = Math.min(-debtor.getValue(), creditor.getValue());
            transactions.add(new Transaction(debtor.getKey(), creditor.getKey(), amount));

            double newDebt = debtor.getValue() + amount;
            double newCredit = creditor.getValue() - amount;

            if (newDebt < 0) {
                debtors.offer(new AbstractMap.SimpleEntry<>(debtor.getKey(), newDebt));
            }
            if (newCredit > 0) {
                creditors.offer(new AbstractMap.SimpleEntry<>(creditor.getKey(), newCredit));
            }
        }

        return transactions;
    }
}