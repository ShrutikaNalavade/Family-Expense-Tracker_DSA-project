package service;

import mode1.*;
import java.util.*;

public class ReportService {
    private static final String[] MONTHS = {"Jan", "Feb", "Mar", /*...*/};
    private static final int MAX_CHART_WIDTH = 50;

    public void generateExpenseReport(List<Expense> expenses, String filterType, String filterValue) {
        // Implementation for generating various reports
    }

    public void showTrendAnalysis(List<Expense> expenses, int year, String category) {
        Map<String, Double> monthlySpending = new LinkedHashMap<>();
        // Calculate monthly spending
        // Display as bar chart
    }

    // Other reporting methods...
}