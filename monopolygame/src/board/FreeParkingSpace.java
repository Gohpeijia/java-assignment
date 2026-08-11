package board;
import player.Player;

public class FreeParkingSpace extends Space {
    private final String name;

    public FreeParkingSpace(String name, int position) {
    	super(name, position);
        this.name = name;
        this.position = position;
    }

    @Override
    public String getName() { return name; }

    @Override
    public void onLand(Player player) { // creating a onland property for free parking
        System.out.println(player.getName() + " landed on Free Parking. Nothing happens. Enjoy the free space!"); 
    }
}