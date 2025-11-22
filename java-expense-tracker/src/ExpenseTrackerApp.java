import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ExpenseTrackerApp {

    private final ExpenseService expenseService;
    private final ReportService reportService;
    private final Scanner scanner;

    public ExpenseTrackerApp() {
        String filePath = "data/expenses.csv"; // file will be created inside "data" folder
        ExpenseRepository repo = new FileExpenseRepository(filePath);
        this.expenseService = new ExpenseService(repo);
        this.reportService = new ReportService(expenseService);
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            handleChoice(choice);
        } while (choice != 0);

        System.out.println("Exiting... Goodbye!");
    }

    private void printMenu() {
        System.out.println("\n==== Expense Tracker ====");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Monthly Summary");
        System.out.println("4. View Category-wise Summary");
        System.out.println("5. View Highest Expense in a Month");
        System.out.println("6. Delete Expense by ID");
        System.out.println("0. Exit");
        System.out.println("=========================");
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 -> addExpenseFlow();
            case 2 -> viewAllExpenses();
            case 3 -> viewMonthlySummary();
            case 4 -> viewCategorySummary();
            case 5 -> viewMaxExpenseInMonth();
            case 6 -> deleteExpense();
            case 0 -> { /* exit handled in loop */ }
            default -> System.out.println("Invalid choice. Please try again.");
        }
    }

    private void addExpenseFlow() {
        System.out.println("\n-- Add Expense --");

        double amount = readDouble("Enter amount: ");

        LocalDate date = null;
        while (date == null) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine();
            try {
                date = LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }

        Category category = null;
        while (category == null) {
            System.out.print("Enter category (FOOD, TRAVEL, SHOPPING, BILLS, ENTERTAINMENT, OTHER): ");
            String catStr = scanner.nextLine().trim().toUpperCase();
            try {
                category = Category.valueOf(catStr);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid category. Please try again.");
            }
        }

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter payment method (Cash/UPI/Card/etc.): ");
        String paymentMethod = scanner.nextLine();

        int id = expenseService.getNextId();
        Expense expense = new Expense(id, date, amount, category, description, paymentMethod);
        expenseService.addExpense(expense);

        System.out.println("Expense added successfully with ID: " + id);
    }

    private void viewAllExpenses() {
        System.out.println("\n-- All Expenses --");
        List<Expense> list = expenseService.getAllExpenses();
        if (list.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        for (Expense e : list) {
            System.out.println(e);
        }
    }

    private void viewMonthlySummary() {
        System.out.println("\n-- Monthly Summary --");
        YearMonth ym = readYearMonth();
        double total = reportService.getTotalForMonth(ym);
        System.out.printf("Total expenses for %s: %.2f%n", ym, total);
    }

    private void viewCategorySummary() {
        System.out.println("\n-- Category-wise Summary --");
        Map<Category, Double> totals = reportService.getCategoryWiseTotal();
        if (totals.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        for (Map.Entry<Category, Double> entry : totals.entrySet()) {
            System.out.printf("%s: %.2f%n", entry.getKey(), entry.getValue());
        }
    }

    private void viewMaxExpenseInMonth() {
        System.out.println("\n-- Highest Expense in Month --");
        YearMonth ym = readYearMonth();
        Expense max = reportService.getMaxExpenseInMonth(ym);
        if (max == null) {
            System.out.println("No expenses for " + ym);
        } else {
            System.out.println("Highest expense in " + ym + ":");
            System.out.println(max);
        }
    }

    private void deleteExpense() {
        System.out.println("\n-- Delete Expense --");
        int id = readInt("Enter expense ID to delete: ");
        boolean removed = expenseService.deleteExpenseById(id);
        if (removed) {
            System.out.println("Expense deleted successfully.");
        } else {
            System.out.println("Expense with ID " + id + " not found.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine();
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }

    private YearMonth readYearMonth() {
        while (true) {
            System.out.print("Enter month (YYYY-MM): ");
            String ymStr = scanner.nextLine();
            try {
                return YearMonth.parse(ymStr);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid month format. Please try again.");
            }
        }
    }
}
