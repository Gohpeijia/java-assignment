package finance;

import player.Player;

public class PlayerTransaction extends Transaction {
    private final Player sender;
    private final Player receiver;

    public PlayerTransaction(
            Player sender,
            Player receiver,
            double amount,
            String description) {
        super(amount, description);

        if (sender == null || receiver == null) {
            throw new IllegalArgumentException("Mr Monopoly says: The sender and receiver cannot be null!.");
        }
        if (sender == receiver) {
            throw new IllegalArgumentException("Mr Monopoly says: The sender and receiver cannot be the same player!.");
        }

        this.sender = sender;
        this.receiver = receiver;
    }

    @Override
    public void transfer() {
        if (isCompleted()) {
            System.out.println("Mr Monopoly says: The transaction has already been completed!");
            return;
        }

        double actualPaid = getAmount();
        if (sender.getBalance() < getAmount()) {
            actualPaid = sender.getBalance();
            System.out.println("Mr Monopoly says: " + sender.getName() + " has insufficient funds to pay "
                    + receiver.getName() + " and goes bankrupt!");
        }

        sender.deductMoney(getAmount());
        receiver.addMoney(actualPaid);

        this.isCompleted = true;
        System.out.println("Mr Monopoly says: " + sender.getName() + " has successfully paid RM " + getAmount() + " to "
                + receiver.getName() + ".");
        displayTransactionDetails();
    }

    public Player getSender() {
        return sender;
    }

    public Player getReceiver() {
        return receiver;
    }

}
