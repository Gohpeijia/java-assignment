package finance;

import player.Player;

public class Bank {
    private double totalMoney;

    public Bank() {
        this(200000.00);
    }

    public Bank(double totalMoney) {
        if (totalMoney < 0) {
            throw new IllegalArgumentException("Mr Monopoly says: The bank's starting money cannot be negative!");
        }
        this.totalMoney = totalMoney;
    }

    public double getTotalMoney() {
        return totalMoney;
    }

    public void payPlayerMoney(Player player, double amount) {
        if (player == null) {
            throw new IllegalArgumentException("Mr Monopoly says: The player cannot be null!");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Mr Monopoly says: The amount has to be positive!");
        }

        if (amount > totalMoney) {
            throw new IllegalArgumentException("Mr Monopoly says: Not enough money in the bank!");
        }
        totalMoney -= amount;
        player.addMoney(amount);

        System.out.println("Mr Monopoly says: The bank has paid RM " + amount + " to " + player.getName());
    }

    public void receivePlayerMoney(Player player, double amount) {
        if (player == null) {
            throw new IllegalArgumentException("Mr Monopoly says: The player cannot be null!");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Mr Monopoly says: The amount has to be positive!");
        }
        player.deductMoney(amount);
        totalMoney += amount;

        System.out.println("Mr Monopoly says: " + player.getName() + " has paid RM " + amount + " to the bank");
    }

    public void displayBankInfo() {
        System.out.println("Mr Monopoly says: The Bank Balance is RM" + totalMoney);
    }

}
