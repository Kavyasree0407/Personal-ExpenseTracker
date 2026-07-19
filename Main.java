import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseTracker tracker = new ExpenseTracker();

        int choice;

        do {
            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Category Summary");
            System.out.println("4. Monthly Summary");
            System.out.println("5. Total Expense");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter date (yyyy-MM-dd) or press Enter for today: ");
                    String dateInput = sc.nextLine().trim();
                    LocalDate date;

                    if (dateInput.isEmpty()) {
                        date = LocalDate.now();
                    } else {
                        try {
                            date = LocalDate.parse(dateInput, DateTimeFormatter.ISO_LOCAL_DATE);
                        } catch (DateTimeParseException e) {
                            System.out.println("Invalid date. Using today's date instead.");
                            date = LocalDate.now();
                        }
                    }

                    tracker.addExpense(category, description, amount, date);
                    break;

                case 2:
                    tracker.viewExpenses();
                    break;

                case 3:
                    tracker.showCategorySummary();
                    break;

                case 4:
                    tracker.showMonthlySummary();
                    break;

                case 5:
                    tracker.showTotalExpense();
                    break;

                case 6:
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}