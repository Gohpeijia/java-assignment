package board;
import player.Player;

public class VisitJailSpace extends Space {
    private final String name;

    public VisitJailSpace(String name, int position) {
    	super(name, position);
        this.name = name;
        this.position = position;
    }

    @Override
    public String getName() { return name; }

    @Override
    public void onLand(Player player) { // onland property for jail space, this is visitor so no effect
        System.out.println(player.getName() + " is Just Visiting Jail. No penalty."); 
    }
}