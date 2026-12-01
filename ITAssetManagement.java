import java.util.Scanner;

public class ITAssetManagement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the IT Asset Management System");

        System.out.print("Enter Asset Number: ");

        String assetnumber = scanner.nextLine();

        System.out.println("Asset Number: " + assetnumber);

    }
}