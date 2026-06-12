package mode1;

public class ExpenseCategory {
    private final String name;
    private final double limit;

    public ExpenseCategory(String name, double limit) {
        this.name = name;
        this.limit = limit;
    }

    // Getters
    public double getLimit() { return limit; }
    public String getName() { return name; }
}
