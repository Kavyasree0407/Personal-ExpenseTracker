import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseTracker {
    private ArrayList<Expense> expenses;
    private HashMap<String, Double> categorySummary;
    private HashMap<String, Double> monthlySummary;

    public ExpenseTracker() {
        expenses = new ArrayList<>();
        categorySummary = new HashMap<>();
        monthlySummary = new HashMap<>();
    }

    public void addExpense(String category, String description, double amount, LocalDate date) {
        if (category == null || category.trim().isEmpty()) {
            System.out.println("Category cannot be empty.");
            return;
        }

        if (description == null || description.trim().isEmpty()) {
            System.out.println("Description cannot be empty.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        Expense expense = new Expense(category.trim(), description.trim(), amount, date);
        expenses.add(expense);

        String categoryKey = category.trim();
        categorySummary.put(categoryKey, categorySummary.getOrDefault(categoryKey, 0.0) + amount);

        String monthKey = expense.getMonthKey();
        monthlySummary.put(monthKey, monthlySummary.getOrDefault(monthKey, 0.0) + amount);

        System.out.println("Expense added successfully!");
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n------ ALL EXPENSES ------");
        for (Expense expense : expenses) {
            expense.displayExpense();
        }
    }

    public void showCategorySummary() {
        if (categorySummary.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n------ CATEGORY SUMMARY ------");
        for (String category : categorySummary.keySet()) {
            System.out.println(category + " : ₹" + String.format("%.2f", categorySummary.get(category)));
        }
    }

    public void showMonthlySummary() {
        if (monthlySummary.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n------ MONTHLY SUMMARY ------");
        for (String month : monthlySummary.keySet()) {
            System.out.println(month + " : ₹" + String.format("%.2f", monthlySummary.get(month)));
        }
    }

    
    public void showTotalExpense() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.println("\nTotal expenses : ₹" + String.format("%.2f", total));
    }
}