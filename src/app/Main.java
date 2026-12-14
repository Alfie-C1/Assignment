package app;
import java.util.Scanner;
import logic.AuditLog;
import logic.Inventory;
import model.Asset;
import model.Laptop;
import model.MobilePhone;
import model.Monitor;
import model.StaffMember;
import view.InputHelper;

//Starts the program and runs the main menu
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHelper input = new InputHelper(scanner);
        Inventory inventory = new Inventory();
        AuditLog log = new AuditLog();

        System.out.println("=== IT Asset Management System ===");
        String userName = input.readText("Please enter your name:");
        System.out.println("Welcome, " + userName + ".");

        //Keeps showing the menu until the user exits
        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readIntInRange("Please select an option (1-12):", 1, 12);

            switch (choice) {
                case 1:
                    addAsset(input, inventory, log);
                    break;
                case 2:
                    viewAllAssets(inventory);
                    break;
                case 3:
                    searchByTag(input, inventory);
                    break;
                case 4:
                    addStaff(input, inventory, log);
                    break;
                case 5:
                    viewAllStaff(inventory);
                    break;
                case 6:
                    assignAsset(input, inventory, log);
                    break;
                case 7:
                    returnAsset(input, inventory, log);
                    break;
                case 8:
                    changeStatus(input, inventory, log);
                    break;
                case 9:
                    statusSummary(inventory);
                    break;
                case 10:
                    valueReport(input, inventory);
                    break;
                case 11:
                    viewAuditLog(log);
                    break;
                case 12:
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
        System.out.println("4. Add a staff member");
        System.out.println("5. View all staff");
        System.out.println("6. Assign an asset to a staff member");
        System.out.println("7. Return an asset");
        System.out.println("8. Mark an asset as faulty, repaired or retired");
        System.out.println("9. Status summary");
        System.out.println("10. Asset value report");
        System.out.println("11. View audit log");
        System.out.println("12. Exit");
    }
    //Asks for the details and adds the asset to the inventory
    private static void addAsset(InputHelper input, Inventory inventory, AuditLog log) {
        String tag = input.readText("Enter the asset tag (e.g. LAP001):").toUpperCase();

        //Checked straight away so the user doesn't type everything else for nothing
        if (inventory.tagExists(tag)) {
            System.out.println("An asset with the tag " + tag + " already exists.");
            return;
        }

        System.out.println("What type of asset is it?");
        System.out.println("1. Laptop");
        System.out.println("2. Monitor");
        System.out.println("3. Mobile phone");
        int type = input.readIntInRange("Select a type (1-3):", 1, 3);

        String name = input.readText("Enter the asset name (e.g. Dell Latitude 5440):");
        int price = input.readIntInRange("Enter the purchase price in whole pounds:", 0, 100000);

        //The variable is an Asset, but the object is whichever subclass was picked
        Asset asset = null;
        switch (type) {
            case 1:
                int ram = input.readIntInRange("Enter the RAM in GB:", 1, 256);
                asset = new Laptop(tag, name, price, ram);
                break;
            case 2:
                int size = input.readIntInRange("Enter the screen size in inches:", 10, 100);
                asset = new Monitor(tag, name, price, size);
                break;
            case 3:
                String number = input.readText("Enter the phone number:");
                asset = new MobilePhone(tag, name, price, number);
                break;
        }
        inventory.addAsset(asset);
        log.add("Added " + asset.getType() + " " + tag);
        System.out.println("Asset added: " + asset);
    }
    //Lists every asset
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
    //Asks for the details and adds a new staff member
    private static void addStaff(InputHelper input, Inventory inventory, AuditLog log) {
        String staffId = input.readText("Enter the staff ID (e.g. S001):").toUpperCase();

        if (inventory.findStaffById(staffId) != null) {
            System.out.println("A staff member with the ID " + staffId + " already exists.");
            return;
        }

        String name = input.readText("Enter their full name:");
        String department = input.readText("Enter their department (e.g. Finance):");

        StaffMember member = new StaffMember(staffId, name, department);
        inventory.addStaff(member);
        log.add("Added staff member " + staffId + " (" + name + ")");
        System.out.println("Staff member added: " + member);
    }
    //Lists every staff member and how many assets they have
    private static void viewAllStaff(Inventory inventory) {
        if (inventory.getStaffCount() == 0) {
            System.out.println("There are no staff members yet.");
            return;
        }
        System.out.println("All staff (" + inventory.getStaffCount() + "):");
        for (int i = 0; i < inventory.getStaffCount(); i++) {
            StaffMember member = inventory.getStaffAt(i);
            System.out.println((i + 1) + ". " + member + " | Assets: " + inventory.countAssetsFor(member));
        }
    }
    //Gives an available asset to a staff member
    private static void assignAsset(InputHelper input, Inventory inventory, AuditLog log) {
        //Nothing to do if either list is empty
        if (inventory.getCount() == 0 || inventory.getStaffCount() == 0) {
            System.out.println("You need at least one asset and one staff member first.");
            return;
        }

        String tag = input.readText("Enter the asset tag:");
        Asset asset = inventory.findByTag(tag);
        if (asset == null) {
            System.out.println("No asset found with the tag " + tag.toUpperCase() + ".");
            return;
        }
        if (!asset.isAvailable()) {
            System.out.println(asset.getAssetTag() + " is not available (" + asset.getStatus() + ").");
            return;
        }

        String staffId = input.readText("Enter the staff ID:");
        StaffMember member = inventory.findStaffById(staffId);
        if (member == null) {
            System.out.println("No staff member found with the ID " + staffId.toUpperCase() + ".");
            return;
        }

        asset.assignTo(member);
        log.add("Assigned " + asset.getAssetTag() + " to " + member.getName());
        System.out.println(asset.getAssetTag() + " has been assigned to " + member.getName() + ".");
    }
    //Takes an asset back from whoever has it
    private static void returnAsset(InputHelper input, Inventory inventory, AuditLog log) {
        String tag = input.readText("Enter the tag of the asset being returned:");
        Asset asset = inventory.findByTag(tag);
        if (asset == null) {
            System.out.println("No asset found with the tag " + tag.toUpperCase() + ".");
            return;
        }

        //Saved before returning
        StaffMember previousOwner = asset.getAssignedTo();
        if (asset.returnAsset()) {
            log.add(previousOwner.getName() + " returned " + asset.getAssetTag());
            System.out.println(asset.getAssetTag() + " has been returned by " + previousOwner.getName() + ".");
        } else {
            System.out.println(asset.getAssetTag() + " isn't assigned to anyone.");
        }
    }
    //Shows what each asset is worth now and in the future
    private static void valueReport(InputHelper input, Inventory inventory) {
        if (inventory.getCount() == 0) {
            System.out.println("There are no assets to report on.");
            return;
        }
        int years = input.readIntInRange("How many years ahead? (0-10):", 0, 10);

        System.out.println("Value report after " + years + " year(s):");
        for (int i = 0; i < inventory.getCount(); i++) {
            Asset asset = inventory.getAssetAt(i);
            //Same method call, but each type works it out differently
            System.out.println(asset.getAssetTag() + " (" + asset.getType() + "): £"
                    + asset.getPurchasePrice() + " -> £" + asset.getValueAfter(years));
        }
        System.out.println("Total paid: £" + inventory.getTotalPurchaseValue());
        System.out.println("Total value after " + years + " year(s): £" + inventory.getTotalValueAfter(years));
    }
    //Marks an asset as faulty, repaired or retired
    private static void changeStatus(InputHelper input, Inventory inventory, AuditLog log) {
        String tag = input.readText("Enter the asset tag:");
        Asset asset = inventory.findByTag(tag);
        if (asset == null) {
            System.out.println("No asset found with the tag " + tag.toUpperCase() + ".");
            return;
        }
        System.out.println("Current: " + asset);
        System.out.println("1. Mark as faulty");
        System.out.println("2. Mark as repaired");
        System.out.println("3. Retire");
        int option = input.readIntInRange("Select an option (1-3):", 1, 3);

        //Saved first because faulty and retired both clear it
        StaffMember holder = asset.getAssignedTo();
        boolean changed = false;
        String action = "";
        switch (option) {
            case 1:
                changed = asset.markFaulty();
                action = "marked faulty";
                break;
            case 2:
                changed = asset.markRepaired();
                action = "marked repaired";
                break;
            case 3:
                //Retiring can't be undone
                if (!input.readYesNo("Retiring is permanent. Are you sure?")) {
                    System.out.println("Cancelled.");
                    return;
                }
                changed = asset.retire();
                action = "retired";
                break;
        }

        if (!changed) {
            System.out.println("That can't be done while " + asset.getAssetTag() + " is " + asset.getStatus() + ".");
            return;
        }
        log.add(asset.getAssetTag() + " " + action);
        System.out.println(asset.getAssetTag() + " has been " + action + ".");
        if (holder != null) {
            System.out.println("It has been taken back from " + holder.getName() + ".");
        }
    }
    //Shows how many assets have each status
    private static void statusSummary(Inventory inventory) {
        if (inventory.getCount() == 0) {
            System.out.println("There are no assets yet.");
            return;
        }
        //Array of statuses so the loop handles them all the same way
        String[] statuses = {"Available", "Assigned", "Faulty", "Retired"};
        System.out.println("Status summary (" + inventory.getCount() + " assets):");
        for (String status : statuses) {
            System.out.println(status + ": " + inventory.countByStatus(status));
        }
    }
    //Prints every logged action, oldest first
    private static void viewAuditLog(AuditLog log) {
        if (log.isEmpty()) {
            System.out.println("Nothing has been logged yet.");
            return;
        }
        System.out.println("Audit log (" + log.getCount() + " entries):");
        for (int i = 0; i < log.getCount(); i++) {
            System.out.println((i + 1) + ". " + log.getEntry(i));
        }
    }
}
