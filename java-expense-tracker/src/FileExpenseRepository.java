import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileExpenseRepository implements ExpenseRepository {

    private final String fileName;

    public FileExpenseRepository(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {
            return expenses; // empty list if no file yet
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // Skip header if exists
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                // CSV: id,date,amount,category,description,paymentMethod
                String[] parts = line.split(",", 6);
                if (parts.length < 6) continue;

                int id = Integer.parseInt(parts[0]);
                LocalDate date = LocalDate.parse(parts[1]);
                double amount = Double.parseDouble(parts[2]);
                Category category = Category.valueOf(parts[3]);
                String description = parts[4];
                String paymentMethod = parts[5];

                Expense expense = new Expense(id, date, amount, category, description, paymentMethod);
                expenses.add(expense);
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Error loading expenses from file: " + e.getMessage());
        }
        return expenses;
    }

    @Override
    public void saveExpenses(List<Expense> expenses) {
        File file = new File(fileName);
        file.getParentFile().mkdirs(); // ensure directory exists

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Expense e : expenses) {
                // replace commas in description/paymentMethod to avoid breaking CSV
                String safeDesc = e.getDescription().replace(",", " ");
                String safePayment = e.getPaymentMethod().replace(",", " ");

                String line = String.format("%d,%s,%.2f,%s,%s,%s",
                        e.getId(),
                        e.getDate().toString(),
                        e.getAmount(),
                        e.getCategory().name(),
                        safeDesc,
                        safePayment
                );
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses to file: " + e.getMessage());
        }
    }
}
