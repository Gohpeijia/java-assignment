import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean play = true;

        System.out.println("==============================");
        System.out.println("    Welcome to the Game!      ");
        System.out.println("==============================");

        while (play) {
            System.out.println("Main Menu:");
            System.out.println("1. Start Game");
            System.out.println("2. Exit");
            System.out.print("Please enter your choice (1 or 2): ");

            // read user input
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    System.out.println("\nStarting the game...");
                    GameEngine engine = new GameEngine();
                    engine.initGame();
                    break;
                    
                case "2":
                    System.out.println("Exiting the game. Goodbye!");
                    play = false; 
                    break;
                    
                default:
                    System.out.println("Invalid input. Please type 1 or 2.");
                    break;
            }
        }

        scanner.close();
    }
}