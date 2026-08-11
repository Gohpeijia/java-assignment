package board;
import finance.Bank;
import java.util.Scanner;

public class RailroadSpace extends PurchasableSpace {

    public RailroadSpace(String name, int position, Bank bank, Scanner scanner) {
        super(name, position, 200, bank, scanner); // all railroads cost a flat $200
 }
    public int calculateRent() {
        if (owner == null) return 0;
        int count = owner.getRailroadCount();
        // Monopoly scaling: 1=$25, 2=$50, 3=$100, 4=$200
        return 25 * (int) Math.pow(2, count - 1);
    }
}