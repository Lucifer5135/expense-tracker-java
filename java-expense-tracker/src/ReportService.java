import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportService {

    private final ExpenseService expenseService;

    public ReportService(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    public double getTotalForMonth(YearMonth month) {
        List<Expense> list = expenseService.getExpensesByMonth(month);
        double total = 0.0;
        for (Expense e : list) {
            total += e.getAmount();
        }
        return total;
    }

    public Map<Category, Double> getCategoryWiseTotal() {
        Map<Category, Double> totals = new HashMap<>();
        for (Expense e : expenseService.getAllExpenses()) {
            Category c = e.getCategory();
            totals.put(c, totals.getOrDefault(c, 0.0) + e.getAmount());
        }
        return totals;
    }

    public Expense getMaxExpenseInMonth(YearMonth month) {
        List<Expense> list = expenseService.getExpensesByMonth(month);
        Expense max = null;
        for (Expense e : list) {
            if (max == null || e.getAmount() > max.getAmount()) {
                max = e;
            }
        }
        return max;
    }
}
