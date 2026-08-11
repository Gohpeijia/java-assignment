package board;
import finance.Bank;
import java.util.Scanner;

public class PropertySpace extends PurchasableSpace {
    private final int rent; // fixed rent, set at board setup

    public PropertySpace(String name, int position, int price, int rent, Bank bank, Scanner scanner) {
        super(name, position, price, bank, scanner);
        this.rent = rent;
    }

    @Override
    public int calculateRent() {
        return rent; // static rent, doesn't depend on how many properties are owned
    }

    public int getRent() { return rent; }
}