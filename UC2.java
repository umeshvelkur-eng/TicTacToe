import java.util.Random;

public class UC2 {

    public static void main(String[] args) {

        // Step 1: Create Random object
        Random rand = new Random();

        // Step 2: Toss (0 or 1)
        int toss = rand.nextInt(2); // 0 or 1

        // Step 3: Game state variables
        char humanSymbol;
        char computerSymbol;
        String currentPlayer;

        // Step 4: Decide who plays first & assign symbols
        if (toss == 0) {
            humanSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = "Human";
            System.out.println("Human won the toss!");
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = "Computer";
            System.out.println("Computer won the toss!");
        }

        // Step 5: Display assigned symbols and first player
        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);
    }
}