package board;
import player.Player;
import finance.Bank;

public class GoSpace extends Space {
	private final Bank bank;

	public GoSpace(Bank bank) {
        super("GO", 0);
        this.bank = bank; 
    }

    @Override
    public String getName() { return "GO"; }

    @Override
    public void onLand(Player player) {
        System.out.println(player.getName() + " landed exactly on GO! Collect RM200.");
        bank.payPlayerMoney(player, 200);
    }
}