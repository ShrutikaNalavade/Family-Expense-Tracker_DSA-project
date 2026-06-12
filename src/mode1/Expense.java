package mode1;

import java.time.LocalDate;

public class Expense {
    private String username;
    private String category;
    private double amount;
    private String date;
    private LocalDate localDate;

    public Expense(String username, String category, double amount, String date, LocalDate localDate) {
        this.username = username;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.localDate = localDate;
    }

    // Getters and Setters
    public String getUsername() { return username; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public LocalDate getLocalDate() { return localDate; }
    public void setAmount(double amount) { this.amount = amount; }
}