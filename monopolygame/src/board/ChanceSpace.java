package board;
import player.Player;
import finance.Bank;
import java.util.Random;

public class ChanceSpace extends Space { // inheritance, gets the properties of space class, but u can add ur own 
	private final Bank bank;
    private static final Random random = new Random();

    public ChanceSpace(String name, int position, Bank bank) {
    	super(name, position);
        this.bank = bank;
    }

    @Override
    public void onLand(Player player) {
        int event = random.nextInt(3); // generates a random number
        switch (event) { // based on the number, pull ONE case only (-> doesn't fall through, unlike ':')
            case 0 -> { System.out.println("Chance: Collect RM50!"); bank.payPlayerMoney(player, 50); }
            case 1 -> { System.out.println("Chance: Unlucky :( Pay RM50 fine!"); bank.receivePlayerMoney(player, 50); }
            case 2 -> System.out.println("Chance: Peace and quiet......nothing happens!");
        }
    }
}