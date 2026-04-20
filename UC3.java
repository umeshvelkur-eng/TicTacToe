import java.util.Scanner;

public class UC3 {

    // Method to get user input
    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = sc.nextInt();

        return slot; // return the entered value
    }

    public static void main(String[] args) {

        // Call the method
        int userSlot = getUserInput();

        // Display the entered value
        System.out.println("You selected slot: " + userSlot);
    }
}