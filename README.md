IT Asset Management System

Github link: https://github.com/Alfie-C1/Assignment

A console program in Java for keeping track of a company's IT equipment (laptops, monitors and mobile phones), who it's been given to, and what it's worth.

What it does

When you run it, it asks for your name and then shows a menu:

1. Add a new asset (laptop, monitor or mobile phone)
2. View all assets
3. Search for an asset by its tag
4. Add a staff member
5. View all staff, and how many assets each one has
6. Assign an asset to a staff member
7. Return an asset
8. Mark an asset as faulty, repaired or retired
9. Status summary (how many are Available, Assigned, Faulty or Retired)
10. Asset value report (what everything will be worth after a number of years)
11. View the audit log (a history of everything that's been done)
12. Exit

All input is checked, so typing letters, blanks, or numbers outside the range just asks you again instead of crashing.

How to run it

In VS Code
1. Open the Assignment folder (File > Open Folder).
2. Open src/app/Main.java.
3. Click Run above main.

How to run the tests

Open src/test/SystemTest.java and click **Run** above main.

It runs 37 tests and prints each one with its test data, expected result, actual result and PASS/FAIL, then a total at the end.

The menu tests I did by hand are in TestPlan.xlsx.

How the code is organised

| Package | Files | What's in it |
|---|---|---|
| app | Main | The menu and everything the user sees |
| Model | Asset, Laptop, Monitor, MobilePhone, StaffMember, Depreciable | The objects being stored |
| logic | Inventory, AuditLog | Stores the assets and staff, and the history log |
| view | InputHelper | Reads and checks all keyboard input |
| test | SystemTest | Tests for the classes above |

- Abstract class and inheritance: Asset is abstract, and Laptop, Monitor and Mobile Phone extend it.
- Interface: Asset implements Depreciable, which has getDepreciationRate() and getValueAfter().
- Polymorphism: the value report loops through every Asset and calls the same methods, but each type gives its own name and loses value at its own rate.
- Encapsulation: all fields are private. An asset's status can only be changed through methods like assignTo() and markFaulty(), so it can't end up in an impossible state like a retired laptop being assigned to someone.

Version control

The project was built in stages and committed to Git after each one. The commit history is in the .git folder.
