package app;
import java.util.Scanner;
import logic.Inventory;
import model.Asset;
import view.InputHelper;

//Starts the program and runs the main menu
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);
        Inventory inventory = new Inventory();

        System.out.println("=== IT Asset Management System ===");
        String userName = input.readText("Please enter your name:");
        System.out.println("Welcome, " + userName + ".");

        //Keeps showing the menu until the user exits
        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readIntInRange("Please select an option (1-4):", 1, 4);

            switch (choice) {
                case 1:
                    addAsset(input, inventory);
                    break;
                case 2:
                    viewAllAssets(inventory);
                    break;
                case 3:
                    searchByTag(input, inventory);
                    break;
                case 4:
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
        System.out.println("3. Search for an asset by tag");
        System.out.println("4. Exit");
    }
    //Asks for the details and adds the asset to the inventory
    private static void addAsset(InputHelper input, Inventory inventory) {
        String tag = input.readText("Enter the asset tag (e.g. LAP001):").toUpperCase();

        //Checked straight away so the user doesn't type everything else for nothing
        if (inventory.tagExists(tag)) {
            System.out.println("An asset with the tag " + tag + " already exists.");
            return;
        }

        String name = input.readText("Enter the asset name (e.g. Dell Latitude 5440):");
        int price = input.readIntInRange("Enter the purchase price in whole pounds:", 0, 100000);

        Asset asset = new Asset(tag, name, price);
        inventory.addAsset(asset);
        System.out.println("Asset added: " + asset);
    }
    //Lists every asset, or a message if there are none
    private static void viewAllAssets(Inventory inventory) {
        if (inventory.getCount() == 0) {
            System.out.println("There are no assets yet.");
            return;
        }
        System.out.println("All assets (" + inventory.getCount() + "):");
        for (int i = 0; i < inventory.getCount(); i++) {
            System.out.println((i + 1) + ". " + inventory.getAssetAt(i));
        }
    }
    //Finds and shows one asset by its tag
    private static void searchByTag(InputHelper input, Inventory inventory) {
        String tag = input.readText("Enter the asset tag to search for:");
        Asset asset = inventory.findByTag(tag);
        if (asset == null) {
            System.out.println("No asset found with the tag " + tag.toUpperCase() + ".");
        } else {
            System.out.println("Found: " + asset);
        }
    }
}
