package mode1;

public record BudgetAlert(String category, double percentage) implements Comparable<BudgetAlert> {
    public int compareTo(BudgetAlert o) {
        return Double.compare(o.percentage(), this.percentage());
    }
}