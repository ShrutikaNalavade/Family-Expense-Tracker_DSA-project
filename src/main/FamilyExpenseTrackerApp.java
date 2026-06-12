package main;

import service.*;
import java.util.Scanner;

public class FamilyExpenseTrackerApp {
    private final AuthService authService;
    private final ExpenseService expenseService;
    private final BudgetService budgetService;
    private final ReportService reportService;
    private final Scanner scanner;

    public FamilyExpenseTrackerApp() {
        this.authService = new AuthService();
        this.expenseService = new ExpenseService();
        this.budgetService = new BudgetService();
        this.reportService = new ReportService();
        this.scanner = new Scanner(System.in);
        budgetService.initializeDefaultCategories();
    }

    public void start() {
        System.out.println("=== Family Expense Tracker ===");
        while (true) {
            System.out.println("1. Register\n2. Login\n3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> System.exit(0);
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void register() {
        // Registration logic using authService
    }

    private void login() {
        // Login logic using authService
        if (authService.isAdminLoggedIn()) {
            showAdminMenu();
        } else {
            showMemberMenu();
        }
    }

    private void showAdminMenu() {
        // Admin menu implementation
    }

    private void showMemberMenu() {
        // Member menu implementation
    }

    public static void main(String[] args) {
        new FamilyExpenseTrackerApp().start();
    }
}