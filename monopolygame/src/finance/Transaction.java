package finance;

public abstract class Transaction {
    private static int nextTransactionId = 1; // Generates a new ID for each transaction carried out.

    private final double amount;
    private final int transactionId;
    private final String description;
    protected boolean isCompleted; // Protected allows the child subclasses to access it through (extends).

    public Transaction(
            double amount,
            String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Mr Monopoly says: The transaction amount must be greater than zero!");
        }

        if (description == null || description.isEmpty()) {
            throw new IllegalArgumentException(
                    "Mr Monopoly says: Description cannot be null or empty!");
        }

        this.amount = amount;
        this.transactionId = nextTransactionId++;
        this.description = description;
        this.isCompleted = false;
    }

    public abstract void transfer();

    public static int getNextTransactionId() {
        return nextTransactionId;
    }

    public double getAmount() {
        return amount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    // Displays info on transaction details.
    protected void displayTransactionDetails() {

        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Description: " + description);
        System.out.println("Amount: RM " + amount);
        System.out.println("Status: " + (isCompleted ? "Completed" : "Pending"));

    }
}