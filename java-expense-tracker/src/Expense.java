import java.time.LocalDate;

public class Expense {
    private int id;
    private LocalDate date;
    private double amount;
    private Category category;
    private String description;
    private String paymentMethod;

    public Expense(int id, LocalDate date, double amount, Category category, String description, String paymentMethod) {
        this.id = id;
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.paymentMethod = paymentMethod;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Date: %s | Amount: %.2f | Category: %s | Payment: %s | Desc: %s",
                id, date, amount, category, paymentMethod, description
        );
    }
}
