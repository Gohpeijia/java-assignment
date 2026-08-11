package board;
import player.Player;

public class Space {
	protected String name;
    protected int position;
    
    
    //constructor
    public Space(String name, int position) {
        this.name = name;
        this.position = position;
    }
    
    //name getter
    public String getName() {
        return name;
    }
 
    public int getPosition() {
        return position;
    }
	
    // Skeleton Method (Fixes line 94 error)
    public void onLand(Player player) {
        
    	
    }
}