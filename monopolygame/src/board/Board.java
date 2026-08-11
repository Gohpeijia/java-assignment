package board;
import java.util.ArrayList;
import java.util.List;
import finance.Bank;
import java.util.Scanner;
import java.util.Collections;

public class Board {
	
    private final List<Space> spaces; // the collection Board is built around
    private final Bank bank;
    private final Scanner scanner;
   
    public Board(Bank bank, Scanner scanner) {
    	
        this.spaces = new ArrayList<>(); // creates an empty list of spaces
        this.bank = bank;
        this.scanner = scanner;
    }

    public Board(List<Space> customSpaces, Bank bank, Scanner scanner) { // lets you add custom spaces if you wanna test stuff
        this.spaces = new ArrayList<>(customSpaces);
        this.bank = bank;
        this.scanner = scanner;
    }

   // setting up the board with spaces, properties, and other elements, numbers is the index
    public void setupBoard() {
    // === SECTION 1 ===
    spaces.add(new GoSpace(bank));                                                          // 0  - GO
    spaces.add(new PropertySpace("Old People Place", 1, 60, 15, bank, scanner));                    // 1
    spaces.add(new CommunityChestSpace("Community Chest", 2, bank));                       // 2
    spaces.add(new PropertySpace("Baker Street", 3, 60,20, bank, scanner));                        // 3
    spaces.add(new TaxSpace("Income Tax", 4, 200, bank));                                  // 4
    spaces.add(new RailroadSpace("KTM Railroad", 5, bank, scanner));                          // 5  - Railroad 1
    spaces.add(new PropertySpace("Riverside Avenue", 6, 100, 30, bank, scanner));                   // 6
    spaces.add(new VisitJailSpace("Jail (Just Visiting)", 7));                             // 7  - JAIL

    // === SECTION 2 ===
    spaces.add(new PropertySpace("Harbor Lane", 8, 100, 35, bank, scanner));                        // 8
    spaces.add(new PropertySpace("Kings Boulevard", 9, 140, 40, bank, scanner));                   // 9
    spaces.add(new ChanceSpace("Chance", 10, bank));                                       // 10
    spaces.add(new PropertySpace("China Market", 11, 140, 45, bank, scanner));                     // 11
    spaces.add(new UtilitySpace("Electric Company", 12, bank, scanner));                            // 12 - Utility 1
    spaces.add(new PropertySpace("Central Plaza", 13, 160, 50, bank, scanner));                    // 13
    spaces.add(new FreeParkingSpace("Free Parking", 14));                                  // 14 - FREE PARKING

    // === SECTION 3 ===
    spaces.add(new PropertySpace("Sunset Boulevard", 15, 180, 55, bank, scanner));                 // 15
    spaces.add(new CommunityChestSpace("Community Chest", 16, bank));                      // 16
    spaces.add(new PropertySpace("Sunway Lagoon", 17, 200, 60, bank, scanner));                    // 17
    spaces.add(new RailroadSpace("MRT Railroad", 18, bank, scanner));                         // 18 - Railroad 2
    spaces.add(new PropertySpace("KL Tower", 19, 220, 65, bank, scanner));                         // 19
    spaces.add(new ChanceSpace("Chance", 20, bank));                                       // 20
    spaces.add(new GoToJailSpace("Go To Jail", 21, 7));                                   // 21 - GO TO JAIL

    // === SECTION 4 ===
    spaces.add(new PropertySpace("Petronas Tower", 22, 260, 70, bank, scanner));                   // 22
    spaces.add(new UtilitySpace("Water Works", 23, bank, scanner));                                 // 23 - Utility 2
    spaces.add(new PropertySpace("Bukit Bintang", 24, 300, 75, bank, scanner));                    // 24
    spaces.add(new TaxSpace("Fancy People Tax", 25, 100, bank));                           // 25
    spaces.add(new PropertySpace("Rich Rich People Place", 26, 240, 80, bank, scanner));           // 26
    spaces.add(new ChanceSpace("Chance", 27, bank));                                       // 27
    
}

    public Space getSpaceAt(int position) { 
        return spaces.get(position); // use this when u wanna pull a specific tile
    }

    public List<Space> getSpaces() {
        return Collections.unmodifiableList(spaces); // gets all the spaces on the board 
    }


}
