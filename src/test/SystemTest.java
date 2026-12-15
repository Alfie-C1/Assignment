package test;
import logic.AuditLog;
import logic.Inventory;
import model.Laptop;
import model.MobilePhone;
import model.Monitor;
import model.StaffMember;
import view.InputHelper;

public class SystemTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testInput();
        testAssets();
        testStatuses();
        testInventory();
        testAuditLog();

        System.out.println("Passed: " + passed + ", Failed: " + failed + ", Total: " + (passed + failed));
    }

    private static void test(String id, String description, String testData, String expected, String actual) {
        String status;
        if (expected.equals(actual)) {
            status = "PASS";
            passed++;
        } else {
            status = "FAIL";
            failed++;
        }
        System.out.println(id + " | " + description);
        System.out.println("   Test data: " + testData);
        System.out.println("   Expected:  " + expected);
        System.out.println("   Actual:    " + actual);
        System.out.println("   Status:    " + status);
        System.out.println();
    }
    private static void testInput() {
        test("UT-01", "Valid whole number accepted (typical)", "\"5\"",
                "true", "" + InputHelper.isWholeNumber("5"));
        test("UT-02", "Zero accepted (boundary)", "\"0\"",
                "true", "" + InputHelper.isWholeNumber("0"));
        test("UT-03", "Empty input rejected (invalid)", "\"\"",
                "false", "" + InputHelper.isWholeNumber(""));
        test("UT-04", "Letters rejected (invalid)", "\"abc\"",
                "false", "" + InputHelper.isWholeNumber("abc"));
        test("UT-05", "Negative number rejected (invalid)", "\"-5\"",
                "false", "" + InputHelper.isWholeNumber("-5"));
        test("UT-06", "Decimal rejected (invalid)", "\"2.5\"",
                "false", "" + InputHelper.isWholeNumber("2.5"));
        test("UT-07", "Number over 9 digits rejected (boundary)", "\"1234567890\"",
                "false", "" + InputHelper.isWholeNumber("1234567890"));
        test("UT-08", "Text converted to a number", "\"42\"",
                "42", "" + InputHelper.toWholeNumber("42"));
    }
    private static void testAssets() {
        Laptop laptop = new Laptop("LAP001", "Dell Latitude", 1000, 16);
        Monitor monitor = new Monitor("MON001", "Samsung", 200, 27);
        MobilePhone phone = new MobilePhone("MOB001", "iPhone", 800, "07700 900123");
        StaffMember jane = new StaffMember("S001", "Jane Smith", "Finance");

        test("UT-09", "New asset starts as Available", "New Laptop LAP001",
                "Available", laptop.getStatus());
        test("UT-10", "Assign an available asset (typical)", "LAP001 to Jane Smith",
                "true Assigned", laptop.assignTo(jane) + " " + laptop.getStatus());
        test("UT-11", "Assign an asset that's already assigned (invalid)", "LAP001 to Jane Smith again",
                "false", "" + laptop.assignTo(jane));
        test("UT-12", "Assign to nobody (invalid)", "MON001 to null",
                "false", "" + monitor.assignTo(null));
        test("UT-13", "Return an assigned asset (typical)", "Return LAP001",
                "true Available", laptop.returnAsset() + " " + laptop.getStatus());
        test("UT-14", "Return an asset nobody has (invalid)", "Return LAP001 again",
                "false", "" + laptop.returnAsset());
        test("UT-15", "Each type gives its own name", "Laptop, Monitor, Mobile Phone",
                "Laptop Monitor Mobile Phone", laptop.getType() + " " + monitor.getType() + " " + phone.getType());
        test("UT-16", "Value after 0 years is the price (boundary)", "LAP001 £1000, 0 years",
                "1000.0", "" + laptop.getValueAfter(0));
        test("UT-17", "Laptop loses 25% a year", "LAP001 £1000, 2 years",
                "562.5", "" + laptop.getValueAfter(2));
        test("UT-18", "Monitor loses 15% a year", "MON001 £200, 2 years",
                "144.5", "" + monitor.getValueAfter(2));
        test("UT-19", "Phone loses 35% a year", "MOB001 £800, 2 years",
                "338.0", "" + phone.getValueAfter(2));
    }

    private static void testStatuses() {
        Laptop laptop = new Laptop("LAP001", "Dell Latitude", 1000, 16);
        MobilePhone phone = new MobilePhone("MOB001", "iPhone", 800, "07700 900123");
        StaffMember jane = new StaffMember("S001", "Jane Smith", "Finance");

        laptop.assignTo(jane);
        test("UT-20", "Mark an assigned asset faulty", "LAP001 assigned to Jane",
                "true Faulty null", laptop.markFaulty() + " " + laptop.getStatus() + " " + laptop.getAssignedTo());
        test("UT-21", "Assign a faulty asset (invalid)", "LAP001 is Faulty",
                "false", "" + laptop.assignTo(jane));
        test("UT-22", "Repair a faulty asset", "LAP001 is Faulty",
                "true Available", laptop.markRepaired() + " " + laptop.getStatus());
        test("UT-23", "Repair a working asset (invalid)", "LAP001 is Available",
                "false", "" + laptop.markRepaired());
        test("UT-24", "Retire an asset", "MOB001 is Available",
                "true Retired", phone.retire() + " " + phone.getStatus());
        test("UT-25", "Change a retired asset (invalid)", "MOB001 is Retired: faulty, repair, assign",
                "false false false", phone.markFaulty() + " " + phone.markRepaired() + " " + phone.assignTo(jane));
    }

    private static void testInventory() {
        Inventory inventory = new Inventory();

        test("UT-26", "Empty inventory (edge case)", "No assets added",
                "0 null 0.0", inventory.getCount() + " " + inventory.findByTag("LAP001") + " " + inventory.getTotalPurchaseValue());

        Laptop laptop = new Laptop("LAP001", "Dell Latitude", 1000, 16);
        test("UT-27", "Add an asset (typical)", "LAP001",
                "true 1", inventory.addAsset(laptop) + " " + inventory.getCount());
        test("UT-28", "Add a duplicate tag (invalid)", "Another LAP001",
                "false 1", inventory.addAsset(new Laptop("LAP001", "HP", 500, 8)) + " " + inventory.getCount());
        test("UT-29", "Search ignores case and spaces", "\"  lap001 \"",
                "LAP001", inventory.findByTag("  lap001 ").getAssetTag());
        test("UT-30", "Search for a tag that doesn't exist (invalid)", "\"XYZ999\"",
                "null", "" + inventory.findByTag("XYZ999"));

        StaffMember jane = new StaffMember("S001", "Jane Smith", "Finance");
        test("UT-31", "Add a staff member (typical)", "S001 Jane Smith",
                "true", "" + inventory.addStaff(jane));
        test("UT-32", "Add a duplicate staff ID (invalid)", "Another S001",
                "false", "" + inventory.addStaff(new StaffMember("S001", "Bob", "IT")));

        inventory.addAsset(new Monitor("MON001", "Samsung", 200, 27));
        laptop.assignTo(jane);
        test("UT-33", "Status counts", "LAP001 assigned, MON001 available",
                "Assigned 1, Available 1, Faulty 0",
                "Assigned " + inventory.countByStatus("Assigned") + ", Available " + inventory.countByStatus("Available")
                        + ", Faulty " + inventory.countByStatus("Faulty"));
        test("UT-34", "Total value after 2 years", "£1000 laptop + £200 monitor",
                "1200.0 707.0", inventory.getTotalPurchaseValue() + " " + inventory.getTotalValueAfter(2));
    }

    private static void testAuditLog() {
        AuditLog log = new AuditLog();
        test("UT-35", "Empty log (edge case)", "Nothing added",
                "true 0", log.isEmpty() + " " + log.getCount());

        for (int i = 1; i <= 12; i++) {
            log.add("Entry " + i);
        }
        test("UT-36", "Log grows past 5 without losing entries (boundary)", "12 entries added",
                "12 Entry 1 Entry 12", log.getCount() + " " + log.getEntry(0) + " " + log.getEntry(11));
        test("UT-37", "Position outside the log (invalid)", "Positions 12 and -1",
                "null null", log.getEntry(12) + " " + log.getEntry(-1));
    }
}
