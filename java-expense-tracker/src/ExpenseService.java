import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ExpenseService {

    private final ExpenseRepository repository;
    private final List<Expense> expenses;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
        this.expenses = new ArrayList<>(repository.loadExpenses());
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        repository.saveExpenses(expenses);
    }

    public boolean deleteExpenseById(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);
        if (removed) {
            repository.saveExpenses(expenses);
        }
        return removed;
    }

    public int getNextId() {
        int max = 0;
        for (Expense e : expenses) {
            if (e.getId() > max) {
                max = e.getId();
            }
        }
        return max + 1;
    }

    public List<Expense> getExpensesByMonth(YearMonth month) {
        return expenses.stream()
                .filter(e -> YearMonth.from(e.getDate()).equals(month))
                .collect(Collectors.toList());
    }

    public List<Expense> getExpensesByCategory(Category category) {
        return expenses.stream()
                .filter(e -> e.getCategory() == category)
                .collect(Collectors.toList());
    }
}
