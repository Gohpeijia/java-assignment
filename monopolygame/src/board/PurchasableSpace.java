package board;
import player.Player;
import finance.Bank;
import finance.BankTransaction;
import finance.PlayerTransaction;
import java.util.Scanner;

// Shared parent for any space that can be bought and charges rent (Property, Railroad, later Utility etc.)
public abstract class PurchasableSpace extends Space {
    protected final int price;
    protected Player owner;
    protected final Bank bank;
    protected final Scanner scanner;

    // Rent escalation to speed up the game 
    // used as a way to agak agak how far in the game
    // Every Land call bumps this, so it grows roughly in step with turns taken.
    private static int totalLandings = 0;

    // Turn-based escalation ladder: the more landings that have happened, the higher rent climbs.
    private static final int[] LANDING_THRESHOLDS = { 6, 16, 20, 26, 30 };
    private static final int[] LANDING_MULTIPLIERS = { 2, 3, 4, 5, 6 };

    // How many times THIS specific space has been landed on (by anyone).
    private int timesLanded = 0;

    // Thresholds for the per-space (hot property) escalation.
    private static final int DOUBLE_RENT_AT_VISITS = 3;
    private static final int TRIPLE_RENT_AT_VISITS = 5;

    // Tracks the highest turn-based tier already announced, so the board-wide escalation gets called out the instant it crosses a new tier not just whenever the next rent payment happens to occur.
    private static int lastAnnouncedMultiplier = 1;

    public PurchasableSpace(String name, int position, int price, Bank bank, Scanner scanner) {
        super(name, position);
        this.price = price;
        this.owner = null;
        this.bank = bank;
        this.scanner = scanner;
    }

    // Each subclass decides how its own BASE rent is worked out (before multiplier)
    public abstract int calculateRent();

    // Turn-based (board-wide) multiplier only, based on totalLandings.
    private static int getLandingMultiplier() {
        int multiplier = 1;
        for (int i = 0; i < LANDING_THRESHOLDS.length; i++) {
            if (totalLandings >= LANDING_THRESHOLDS[i]) {
                multiplier = Math.max(multiplier, LANDING_MULTIPLIERS[i]);
            }
        }
        return multiplier;
    }

    // Combines the two escalation rules; takes the higher one instead of stacking them, so rent can't spike out of control and insta-bankrupt someone in one hit.
    private int getRentMultiplier() {
        int multiplier = getLandingMultiplier();

        if (timesLanded >= TRIPLE_RENT_AT_VISITS) {
            multiplier = Math.max(multiplier, 3);
        } else if (timesLanded >= DOUBLE_RENT_AT_VISITS) {
            multiplier = Math.max(multiplier, 2);
        }

        return multiplier;
    }

    @Override
    public void onLand(Player player) {
        totalLandings++;
        timesLanded++;

        // Announce the moment the board-wide rent tier climbs, regardless of whether this particular landing triggers a rent payment.
        int currentLandingMultiplier = getLandingMultiplier();
        if (currentLandingMultiplier > lastAnnouncedMultiplier) {
            lastAnnouncedMultiplier = currentLandingMultiplier;
            System.out.println("");
            System.out.println("------------------------------------------------------------------------------------------------------------");
            System.out.println("Mr Monopoly says: Rent inflation has kicked in! All rent is now boosted x" + currentLandingMultiplier + "!");
            System.out.println("----------------------------------------------------------------------------------------------------------");
            System.out.println("");
        }

        if (owner == null) {
            handleUnowned(player);
        } else if (!owner.equals(player)) {
            handleRent(player);
        } else {
            System.out.println("--> " + player.getName() + " owns this. Welcome back!");
        }
    }

    //  (Y/N loop shared by property & railroad)
    protected void handleUnowned(Player player) {
        System.out.println(getName() + " is unowned. Price: $" + price);

        boolean validChoice = false;
        while (!validChoice) {
            System.out.print("Do you want to buy " + getName() + " for $" + price + "? (Y/N): ");
            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("Y")) {
                validChoice = true;
                if (player.getBalance() >= price) {
                    BankTransaction tx = new BankTransaction(player, bank, (double) price, "Bought: " + getName(), true);
                    tx.transfer();

                    this.setOwner(player);
                    player.addProperty(this);
                    System.out.println("--> " + player.getName() + " successfully bought " + getName() + "!");
                } else {
                    System.out.println("Mr Monopoly says: You don't have enough money to buy this!");
                }
            } else if (choice.equals("N")) {
                validChoice = true;
                System.out.println("--> " + player.getName() + " chose not to buy " + getName() + ".");
            } else { // checking for invalid input (not Y or N)
                System.out.println("--> ERROR: Invalid input! Please type 'Y' for Yes or 'N' for No.");
            }
        }
    }

    //  base amount comes from calculateRent() which  then gets scaled
    protected void handleRent(Player player) {
        int multiplier = getRentMultiplier();
        int rent = calculateRent() * multiplier;

        System.out.println("--> " + player.getName() + " landed on " + getName() + " owned by " + owner.getName() + "!");
        if (multiplier > 1) {
        	System.out.println("");
        	System.out.println("--------------------------------------------------------------------------------------");
            System.out.println("Mr Monopoly says: Rent inflation has kicked in! Rent is boosted x" + multiplier + "!");
            System.out.println("--------------------------------------------------------------------------------------");
            System.out.println("");
        }

        PlayerTransaction rentTx = new PlayerTransaction(player, owner, (double) rent, "Paid rent for " + getName());
        rentTx.transfer();
    }

    public void setOwner(Player player) { this.owner = player; }
    public Player getOwner() { return owner; }
    public int getPrice() { return price; }
}