import java.util.ArrayList;
import java.util.Scanner;
import player.Player;
import board.Board;
import board.Space;
import finance.Bank;			
import tool.Dice;
import finance.BankTransaction;

public class GameEngine {
    // These track the dynamic state of the game
    private boolean isGameOver;
    private Scanner scanner;
    private ArrayList<Player> players;
    private Board board;// The game board composed of Space objects
    private Bank bank;
    private int currentPlayerIndex;
    private Dice dice;
    private int currentConsecutiveDoubles;

    // Cost to pay bail and leave Jail immediately
    private static final double JAIL_BAIL = 50.0;

    // Constructor
    public GameEngine() {
        this.isGameOver = false;
        this.scanner = new Scanner(System.in);
        this.players = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.bank = new Bank();
        this.dice = new Dice();
    }
        
    public void initGame() {
        System.out.println("System: Engine Restarted.");
        this.board = new Board(bank, scanner);
        this.board.setupBoard();
        this.currentConsecutiveDoubles = 0;

	     int numPlayers = 0;
	        boolean isConfirmed = false;
	    
        // Setting up players
	     while (!isConfirmed) {
	            System.out.print("\nEnter number of players (2-5): ");
	            
	            try {
	                numPlayers = Integer.parseInt(scanner.nextLine().trim());
	                
	                // check if the number is within the allowed limits
	                if (numPlayers >= 2 && numPlayers <= 5) {
	                    
	                    // confirm the input	                
	                	System.out.print("You entered " + numPlayers + " players. Is this correct? (Y/N): ");
	                    String confirm = scanner.nextLine().trim().toUpperCase();
	                    
	                    if (confirm.equals("Y")) {
	                        isConfirmed = true; // loop will breaks to continue the game
	                    } else {
	                        System.out.println("--> Setup cancelled. Let's try again.");
	                        // The loop automatically restarts from the top
	                    }
	                    
	                } else { 
	                	//if not in range 2-5
	                    System.out.println("--> Invalid amount! The game only supports 2 to 5 players.");
	                }
	                
	            } catch (NumberFormatException e) {
	                // while type String
	                System.out.println("--> ERROR: Invalid input. Please type a number.");
	            }
	        }
	     
	  // Now that the number is safely confirmed, loop to get their names
	        for (int i = 1; i <= numPlayers; i++) {
	            boolean validName = false;
	            String name = "";
	            
	            // this loop traps the user until they give a good name
	            while (!validName) {
	                System.out.print("Enter Player " + i + " Name: ");
	                name = scanner.nextLine().trim();

	                if (name.isEmpty()) {
	                    System.out.println("--> ERROR: Name cannot be empty.");
	                } else if (!name.matches("[a-zA-Z ]+")) {
	                    // This blocks numbers and symbols
	                    System.out.println("--> ERROR: Name can only contain letters and spaces.");
	                } else {
	                    // check if the name is already taken by another player
	                    boolean isDuplicate = false;
	                    for (Player existingPlayer : players) {
	                        if (existingPlayer.getName().equalsIgnoreCase(name)) {
	                            isDuplicate = true;
	                            break;
	                        }
	                    }

	                    if (isDuplicate) {
	                        System.out.println("--> ERROR: Name already taken! Please choose a different name.");
	                    } else {
	                        validName = true; // name passed all tests
	                    }
	                }
	            }
	            // Add the safely validated player to the game
	            players.add(new Player(name));
	        }
	    
	        System.out.println("\n--> All players registered with $1500.");
	        System.out.println("--> Game Start!");
        start();
	}

    private void start() {
        while (!isGameOver && players.size() > 1) { 
            
            Player currentPlayer = players.get(currentPlayerIndex);
            displayTurnMenu(currentPlayer);
            
            try {
                String input = scanner.nextLine().trim().toLowerCase();
                processCommand(input, currentPlayer);
                
            } catch (IllegalArgumentException e) {
                System.out.println("--> ERROR: Invalid input.");
                System.out.println("--> Error Details: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("--> CRITICAL ERROR: An unexpected exception occurred.");
                e.printStackTrace();
            }
        }
    }
	    
    private void displayTurnMenu(Player currentPlayer) {
        System.out.println("\n------------------------------------------------");
        System.out.println("TURN: " + currentPlayer.getName() + " | BALANCE: $" + currentPlayer.getBalance());
        if (currentPlayer.isInJail()) {
            System.out.println("--> IN JAIL (" + currentPlayer.getJailTurnsRemaining() + " attempt(s) left before forced bail)");
        }
        System.out.println("------------------------------------------------");

        if (currentPlayer.isInJail()) {
            // Jailed players see the pay-or-escape choice directly as their
            // turn menu, instead of picking "roll" first and finding out after.
            System.out.println("1. pay (Pay $" + JAIL_BAIL + " bail to leave immediately)");
            System.out.println("2. roll (Try to roll doubles to escape for free)");
            System.out.println("3. status (View current standing)");
            System.out.println("4. quit (Forfeit the game)");
        } else {
            System.out.println("1. roll (Roll the dice)");
            System.out.println("2. status (View current standing)");
            System.out.println("3. quit (Forfeit the game)");
        }
        System.out.print("> ");
    }

    // Command Processor
    private void processCommand(String command, Player currentPlayer) {
        if (currentPlayer.isInJail()) {
            switch (command) {
                case "pay":
                case "1":
                    payBailAndTakeTurn(currentPlayer);
                    break;
                case "roll":
                case "2":
                    attemptJailEscape(currentPlayer);
                    break;
                case "status":
                case "3":
                    executeStatusAction(currentPlayer);
                    break;
                case "quit":
                case "4":
                    executeQuitAction(currentPlayer);
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
                    break;
            }
            return;
        }

        switch (command) {
            case "roll":
            case "1":
                executeRollAction(currentPlayer);
                break;
            case "status":
            case "2":
                executeStatusAction(currentPlayer);
                break;
            case "quit":
            case "3":
                executeQuitAction(currentPlayer);
                break;
            default:
                System.out.println("Invalid command. Please try again.");
                break;
        }
    }

    

    // team's code are here
    private void executeRollAction(Player player) {
        // Note: jailed players never reach this method - processCommand()
        // routes them to payBailAndTakeTurn()/attemptJailEscape() instead.
        int roll = dice.roll();
        System.out.println("\n--> " + player.getName() + " rolled a " + dice.toString());

        if (dice.isDouble()) {
            currentConsecutiveDoubles++;
        } else {
            currentConsecutiveDoubles = 0;
        }

        // 3 doubles in a row = jail
        if (currentConsecutiveDoubles >= 3) {
            System.out.println("---> 3 doubles in a row! " + player.getName() + " is sent to Jail!");
            player.sendToJail(7); // jail index on the board
            currentConsecutiveDoubles = 0;
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            return; // end turn immediately
        }

        // move the player
        Space landedSpace = movePlayer(player, roll);
        System.out.println("--> Landed on: " + landedSpace.getName());

        // check for bankruptcy after landing
        if (checkBankruptcy(player)) {
            return;
        }

        // doubles = roll again, don't advance turn
        if (dice.isDouble()) {
            System.out.println("--> Doubles! " + player.getName() + " rolls again!");
            return;
        }

        // End turn and pass to next player
        currentConsecutiveDoubles = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    // Player chose "pay" from the jail menu: bail is charged immediately,
    // then they get their normal move for this turn.
    private void payBailAndTakeTurn(Player player) {
        payBailAndRelease(player);

        int roll = dice.roll();
        System.out.println("--> " + player.getName() + " rolled a " + dice.toString());
        finishJailTurnWithMove(player, roll);
    }

    // Player chose "roll" from the jail menu: try to roll doubles to escape
    // for free. After 3 failed attempts, bail is forced so the game doesn't
    // stall out.
    private void attemptJailEscape(Player player) {
        int roll = dice.roll();
        System.out.println("--> " + player.getName() + " rolled a " + dice.toString() + " trying to escape Jail.");

        if (dice.isDouble()) {
            System.out.println("--> Doubles! " + player.getName() + " breaks out of Jail for free!");
            player.releaseFromJail();
            finishJailTurnWithMove(player, roll);
            return;
        }

        // Failed to roll doubles this attempt
        int remaining = player.decrementJailTurn();
        if (remaining <= 0) {
            System.out.println("--> " + player.getName() + " failed to escape 3 times. Bail is forced!");
            payBailAndRelease(player);
            finishJailTurnWithMove(player, roll); // moves using the roll they just made
            return;
        }

        System.out.println("--> No doubles. " + player.getName() + " stays in Jail. (" + player.getJailTurnsRemaining() + " attempt(s) left)");
        currentConsecutiveDoubles = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    private void payBailAndRelease(Player player) {
        BankTransaction tx = new BankTransaction(player, bank, JAIL_BAIL, "Paid bail to leave Jail", true);
        tx.transfer();
        player.releaseFromJail();
        System.out.println("Mr Monopoly says: " + player.getName() + " paid $" + JAIL_BAIL + " bail and is free!");
    }

    // Shared tail end for any jail-exit path that results in an actual move:
    // moves the player, checks bankruptcy, then ends the turn.
    private void finishJailTurnWithMove(Player player, int roll) {
        Space landedSpace = movePlayer(player, roll);
        System.out.println("--> Landed on: " + landedSpace.getName());

        if (checkBankruptcy(player)) {
            return;
        }

        // No bonus re-roll for escaping via doubles - keeps the jail flow
        // predictable instead of chaining into the normal doubles rule.
        currentConsecutiveDoubles = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    private Space movePlayer(Player player, int steps) {
        int oldPosition = player.getPosition();
        int newPosition = (oldPosition + steps) % board.getSpaces().size();

        if (newPosition < oldPosition) {
            System.out.println(player.getName() + " passed GO and collected $200!");
            BankTransaction tx = new BankTransaction(player, bank, 200.00, "Passed GO", false);
            tx.transfer();
        }

        player.setPosition(newPosition);
        Space landedSpace = board.getSpaceAt(newPosition);
        landedSpace.onLand(player);
        return landedSpace;
    }

    private void executeStatusAction(Player player) {
        System.out.println("\n[Status] " + player.getName() + " has $" + player.getBalance());
        System.out.println("[Status] Currently on: " + board.getSpaceAt(player.getPosition()).getName());
        System.out.print("[Status] Owned Properties: ");
        if (player.getOwnedProperties().isEmpty()) {
            System.out.print("None");
        } else {
            for (Space prop : player.getOwnedProperties()) {
                System.out.print("[" + prop.getName() + "] ");
            }
        }
        System.out.println(); // New line after listing properties

        bank.displayBankInfo();
    }

    private void eliminatePlayer(Player player) {
        players.remove(player);
        
        if (players.size() == 1) {
            System.out.println("\n=======================================");
            System.out.println("              GAME OVER!               ");
            System.out.println("=======================================");
            System.out.println("The winner is: " + players.get(0).getName() + "!");
            isGameOver = true;
        } else {
            // Adjust index if we removed the last player in the list
            if (currentPlayerIndex >= players.size()) {
                currentPlayerIndex = 0;
            }
        }
    }

    private void executeQuitAction(Player player) {
        System.out.println("\n--> " + player.getName() + " has forfeited and is removed from the game.");
        eliminatePlayer(player);
    }

    private boolean checkBankruptcy(Player player) {
        if (player.isBankrupt()) {
            System.out.println("\n---> " + player.getName() + " is BANKRUPT and eliminated!");
            eliminatePlayer(player);
            return true;
        }
        return false;
    }



}