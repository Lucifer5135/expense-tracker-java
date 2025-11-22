import java.util.List;

public interface ExpenseRepository {
    List<Expense> loadExpenses();
    void saveExpenses(List<Expense> expenses);
}
