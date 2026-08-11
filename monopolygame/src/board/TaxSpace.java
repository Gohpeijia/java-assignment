package board;
import player.Player;
import finance.BankTransaction;
import finance.Bank;

public class TaxSpace extends Space {
    // We only keep taxAmount! name and position are inherited from Space.
    private final int taxAmount;
    private final Bank bank;

    public TaxSpace(String name, int position, int taxAmount, Bank bank) {
        super(name, position); // Sends name and position up to the parent Space class
        this.taxAmount = taxAmount; // Stores the 200 or 100 sent by Board.java
        this.bank = bank;
    }

    @Override
    public void onLand(Player player) { 
        System.out.println("--> " + player.getName() + " landed on " + getName() + "!");
        
        // Use BankTransaction to process the tax payment
        BankTransaction tx = new BankTransaction(
            player,
            bank,
            (double) taxAmount,
            "Tax Payment: " + getName(),
            true // isPayingBank = true (Player pays the Bank)
        );
        tx.transfer();
        
    }}