package board;
import player.Player;
import finance.Bank;
import finance.PlayerTransaction;
import finance.BankTransaction;
import java.util.Scanner;

public class UtilitySpace extends Space {
    private final int price = 150;
    private final int rent = 50; // fixed rent
    private Player owner;
    private final Bank bank;
    private final Scanner scanner;

    public UtilitySpace(String name, int position, Bank bank, Scanner scanner) {
        super(name, position);
        this.owner = null;
        this.bank = bank;
        this.scanner = scanner;
    }

    @Override
    public void onLand(Player player) {
        if (owner == null) { /*case if unowned */
            System.out.println(getName() + " is unowned. Price: RM" + price);

            boolean validChoice = false;
            while (!validChoice) {
                System.out.print("Buy it? (Y/N): ");
                String choice = scanner.nextLine().trim().toUpperCase();

                if (choice.equals("Y")) { /* case if they say yes */
                    validChoice = true;
                    if (player.getBalance() >= price) {
                        BankTransaction tx = new BankTransaction(player, bank, price, "Bought Utility: " + getName(), true);
                        tx.transfer();
                        this.owner = player;
                        player.addProperty(this);
                        System.out.println(player.getName() + " bought " + getName() + "!");
                    } else {
                        System.out.println("Mr Monopoly says: You don't have enough money to buy this!");
                    }
                } else if (choice.equals("N")) {
                    validChoice = true;
                    System.out.println("--> " + player.getName() + " chose not to buy " + getName() + ".");
                } else {
                    System.out.println("--> ERROR: Invalid input! Please type 'Y' for Yes or 'N' for No.");
                }
            }
        } else if (!owner.equals(player)) { /*case if another player owns it */
            System.out.println(player.getName() + " pays RM" + rent + " to " + owner.getName());
            PlayerTransaction tx = new PlayerTransaction(player, owner, rent, "Utility rent: " + getName());
            tx.transfer();
        } 

        else { /*case where owner is the same as the player */
            System.out.println(player.getName() + " owns this utility.");
        }
    }

    public void setOwner(Player player) {
    	this.owner = player; 
    	}
    
    public Player getOwner() {
    	return owner; 
    	}
    
    public int getPrice() {
    	return price; 
    	}
}