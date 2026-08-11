package board;
import player.Player;
import finance.Bank;
import java.util.Random;

public class CommunityChestSpace extends Space {
    private static final Random random = new Random();
    private final Bank bank;

    public CommunityChestSpace(String name, int position, Bank bank) {
        super(name, position);
        this.bank = bank;
    }

    @Override
    public void onLand(Player player) { /*created a switch case statement for community chest events */
        int event = random.nextInt(3);
        switch (event) {
            case 0 -> { System.out.println("Community Chest: Bank pays you RM100!"); bank.payPlayerMoney(player, 100); }
            case 1 -> { System.out.println("Community Chest: Pay hospital fees RM50!"); bank.receivePlayerMoney(player, 50); }
            case 2 -> System.out.println("Community Chest: Nothing this time!");
        }
    }
}