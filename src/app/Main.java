package app;
import java.util.Scanner;
import model.Asset;
import view.InputHelper;

//Starts the program and runs the main menu
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);

        System.out.println("=== IT Asset Management System ===");
        String userName = input.readText("Please enter your name:");
        System.out.println("Welcome, " + userName + ".");

        //Keeps showing the menu until the user exits
        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readIntInRange("Please select an option (1-3):", 1, 3);

            switch (choice) {
                case 1:
                    addAsset(input);
                    break;
                case 2:
                    System.out.println("Viewing assets isn't available yet.");
                    break;
                case 3:
                    //Only stops if the user confirms with Y
                    running = !input.readYesNo("Are you sure you want to exit?");
                    break;
            }
        }

        System.out.println("Goodbye, " + userName + ".");
        scanner.close();
    }
    //Prints the menu options
    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add a new asset");
        System.out.println("2. View all assets");
        System.out.println("3. Exit");
    }
    //Asks for the details and creates an asset
    private static void addAsset(InputHelper input) {
        String tag = input.readText("Enter the asset tag (e.g. LAP001):").toUpperCase();
        String name = input.readText("Enter the asset name (e.g. Dell Latitude 5440):");
        int price = input.readIntInRange("Enter the purchase price in whole pounds:", 0, 100000);

        Asset asset = new Asset(tag, name, price);
        System.out.println("Asset created: " + asset);
    }
}
