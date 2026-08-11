package board;
import player.Player;

public class GoToJailSpace extends Space {
    private final int jailPosition;

    public GoToJailSpace(String name, int position, int jailPosition) {
    	super(name, position);
        this.jailPosition = jailPosition;
    }

    @Override
    public void onLand(Player player) {
        System.out.println(player.getName() + " is sent to Jail!");
        player.sendToJail(jailPosition); // moves them + starts the 3-turn lockdown clock
    }
}