package mode1;

public class FamilyMember {
    private final String name;
    private final String role;
    private double personalIncome;

    public FamilyMember(String name, String role, double personalIncome) {
        this.name = name;
        this.role = role;
        this.personalIncome = personalIncome;
    }

    // Getters and Setters
    public String getRole() { return role; }
    public String getName() { return name; }
    public double getPersonalIncome() { return personalIncome; }
    public void setPersonalIncome(double income) { this.personalIncome = income; }
}