import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseDAO dao = new ExpenseDAO();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("======================================");
        System.out.println("   Welcome to Expense Tracker App!    ");
        System.out.println("======================================");

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choiceStr = scanner.nextLine();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    System.out.print("Enter Category: ");
                    String category = scanner.nextLine();
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();

                    Expense newExpense = new Expense(0, title, amount, category, date);
                    dao.addExpense(newExpense);
                    break;
                case 2:
                    List<Expense> expenses = dao.viewExpenses();
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses found.");
                    } else {
                        System.out.println("\n--- All Expenses ---");
                        for (Expense e : expenses) {
                            System.out.println(e);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter ID of expense to update: ");
                    int updateId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter New Title: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Enter New Amount: ");
                    double newAmount = Double.parseDouble(scanner.nextLine());
                    System.out.print("Enter New Category: ");
                    String newCategory = scanner.nextLine();
                    System.out.print("Enter New Date (YYYY-MM-DD): ");
                    String newDate = scanner.nextLine();

                    Expense updateExpense = new Expense(updateId, newTitle, newAmount, newCategory, newDate);
                    dao.updateExpense(updateExpense);
                    break;
                case 4:
                    System.out.print("Enter ID of expense to delete: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());
                    dao.deleteExpense(deleteId);
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting the application... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 5.");
            }
        }
        scanner.close();
    }
}
