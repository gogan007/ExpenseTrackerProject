public class Expense {
    private int id;
    private String title;
    private double amount;
    private String category;
    private String expenseDate;

    public Expense() {}

    public Expense(int id, String title, double amount, String category, String expenseDate) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.expenseDate = expenseDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getExpenseDate() { return expenseDate; }
    public void setExpenseDate(String expenseDate) { this.expenseDate = expenseDate; }

    @Override
    public String toString() {
        return String.format("Expense [ID=%d, Title='%s', Amount=%.2f, Category='%s', Date='%s']", id, title, amount, category, expenseDate);
    }
}
