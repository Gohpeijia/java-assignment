package tool;

import java.util.Random;

public class Dice {
    private static final int NUMBER_OF_SIDES = 6; // makes it a constant, cuz dice is always 6 sided

    private final Random random;
    private int firstDie;
    private int secondDie;


    public Dice() {
        this.random = new Random();
        this.firstDie = 1; // sets the starting value of the dice to 1, so it doesn't start at 0
        this.secondDie = 1; // sets the starting value of the dice to 1, so it doesn't start at 0
    }



    public int roll() {
    firstDie = random.nextInt(NUMBER_OF_SIDES) + 1; // generates a random number between 0-5, then adds 1 to make it logical 
    secondDie = random.nextInt(NUMBER_OF_SIDES) + 1;



    return firstDie + secondDie; // totals the two, return value
    
    }


   
    public boolean isDouble() {
        return firstDie == secondDie; //case if double dice 
    }

    public int getFirstDie() { // get die 1 value
        return firstDie;
    }

    public int getSecondDie() { // get die 2 value
        return secondDie;
    }



    @Override
    public String toString() {
        return "Rolled: [" + firstDie + "] [" + secondDie + "] = " + (firstDie + secondDie)
                + (isDouble() ? " (Double!)" : ""); // shows the value of the dice, and if its a double or not
    }

}