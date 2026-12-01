package view;
import java.util.Scanner;

//Handles all user input and checks it is valid
public class InputHelper {

    private Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }
    //Asks again until the input isn't blank
    public String readText(String prompt) {
        System.out.println(prompt);
        String input = scanner.nextLine().trim();
        while (input.length() == 0) {
            System.out.println("This can't be left blank, please try again.");
            input = scanner.nextLine().trim();
        }
        return input;
    }
    //Asks again until a whole number between min and max is entered
    public int readIntInRange(String prompt, int min, int max) {
        System.out.println(prompt);
        String input = scanner.nextLine().trim();
        while (!isWholeNumber(input) || toWholeNumber(input) < min || toWholeNumber(input) > max) {
            System.out.println("Please enter a number from " + min + " to " + max + ".");
            input = scanner.nextLine().trim();
        }
        return toWholeNumber(input);
    }
    //Returns true for Y and false for N
    public boolean readYesNo(String prompt) {
        System.out.println(prompt + " (Y/N)");
        String answer = scanner.nextLine().trim().toLowerCase();
        while (!answer.equals("y") && !answer.equals("n")) {
            System.out.println("Please type Y or N.");
            answer = scanner.nextLine().trim().toLowerCase();
        }
        return answer.equals("y");
    }
    //Checks every character is a digit
    public static boolean isWholeNumber(String text) {
        if (text.length() == 0 || text.length() > 9) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
    //Converts text to a number
    public static int toWholeNumber(String text) {
        int total = 0;
        for (int i = 0; i < text.length(); i++) {
            total = total * 10 + (text.charAt(i) - '0');
        }
        return total;
    }
}
