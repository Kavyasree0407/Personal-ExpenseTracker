import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Expense {
    private String category;
    private String description;
    private double amount;
    private LocalDate date;

    public Expense(String category, String description, double amount, LocalDate date) {
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getMonthKey() {
        return date.format(DateTimeFormatter.ofPattern("yyyy-MM"));
    }

    public void displayExpense() {
        System.out.println("Date        : " + date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        System.out.println("Category    : " + category);
        System.out.println("Description : " + description);
        System.out.println("Amount      : ₹" + String.format("%.2f", amount));
        System.out.println("--------------------------------");
    }
}