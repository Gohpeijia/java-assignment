package finance;

import player.Player;

public class BankTransaction extends Transaction {
    private final Player player;
    private final Bank bank;
    private final boolean isPayingBank;

    public BankTransaction(Player player, Bank bank, double amount, String description, boolean isPayingBank) {
        super(amount, description);

        if (player == null || bank == null) {
            throw new IllegalArgumentException("Mr Monopoly says: The player and bank cannot be null!.");
        }
        this.player = player;
        this.bank = bank;
        this.isPayingBank = isPayingBank;
    }

    @Override
    public void transfer() {
        if (isCompleted) {
            System.out.println("Mr Monopoly says: The transaction has already been completed!");
            return;
        }

        if (isPayingBank) {
            if (player.getBalance() < getAmount()) {
                System.out.println("Mr Monopoly says: " + player.getName() + " has insufficient funds and goes bankrupt!");
            }

            bank.receivePlayerMoney(player, getAmount());
        } else {
            bank.payPlayerMoney(player, getAmount());
        }

        this.isCompleted = true;
        displayTransactionDetails();
    }

    public Player getPlayer() {
        return player;
    }

    public Bank getBank() {
        return bank;
    }

    public boolean isPayingBank() {
        return isPayingBank;
    }

}
