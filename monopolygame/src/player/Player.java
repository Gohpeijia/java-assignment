package player;

import java.util.ArrayList;
import java.util.List;
import board.Space;
import board.RailroadSpace;

public class Player {
    private String name;
    private double balance;
    private int position;
    private boolean bankrupt;
    private List<Space> ownedProperties;

    // --- Jail state (mirrors how `bankrupt` is tracked: pure state, no I/O here) ---
    private boolean inJail;
    private int jailTurnsRemaining;

    // Actually save the name when the player is created
    public Player(String name) {
        this.name = name;
        this.balance = 1500; // Give them starting money
        this.position = 0;
        this.bankrupt = false;  //so we can declare whether they are bankrupt or not!
        this.ownedProperties = new ArrayList<>();
        this.inJail = false;
        this.jailTurnsRemaining = 0;
    }

    // Return the real name instead of ""
    public String getName() {
        return this.name;
    }

    // Return the real balance instead of 0
    public double getBalance() {
        return this.balance;
    }

    public int getPosition() {
        return this.position;
    }

    public boolean isBankrupt() {
        return bankrupt;
    }    

    public void addProperty(Space space) {
        ownedProperties.add(space);
    }

    public List<Space> getOwnedProperties() {
        return ownedProperties;
    }

    public int getRailroadCount() {
        int count = 0;
        for (Space space : ownedProperties) {
            if (space instanceof RailroadSpace) {
                count++;
            }
        }
        return count;
    }

    public void setPosition(int position) {
		if (position < 0) { 
			throw new IllegalArgumentException("Position cannot be negative");
		}
		this.position = position;
	}

    //operations to be used
    public void addMoney(double amount) {
		if (amount < 0) {
			throw new IllegalArgumentException("Amount cannot be negative");
		}
		balance += amount;
	}

    public void deductMoney(double amount) {
		if (amount < 0) {
			throw new IllegalArgumentException("Amount cannot be negative");
		}
		
		balance -= amount;
		
		if(balance <= 0) {
			balance = 0;
			bankrupt = true;   //declaring players bankrupt if balance is not sufficient
		}
	}

    // --- Jail state management ---
    // GoToJailSpace calls this when a player lands there: moves them to jail
    // and starts the 3-turn lockdown clock.
    public void sendToJail(int jailPosition) {
        this.position = jailPosition;
        this.inJail = true;
        this.jailTurnsRemaining = 3;
    }

    // Called when the player pays bail, rolls doubles to escape, or the
    // 3-turn limit runs out and bail is forced.
    public void releaseFromJail() {
        this.inJail = false;
        this.jailTurnsRemaining = 0;
    }

    public boolean isInJail() {
        return inJail;
    }

    public int getJailTurnsRemaining() {
        return jailTurnsRemaining;
    }

    // Used up one failed escape attempt; returns the remaining count so the
    // caller (GameEngine) can tell when forced bail kicks in.
    public int decrementJailTurn() {
        if (jailTurnsRemaining > 0) {
            jailTurnsRemaining--;
        }
        return jailTurnsRemaining;
    }

}