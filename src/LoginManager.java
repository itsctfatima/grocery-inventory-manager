import java.util.*;

public class LoginManager {

    // credentials staff
    static String[] users = {"admin", "fatima", "hazim", "syazreen", "syawal"};
    static String[] pass = {"admin123", "fat123", "haz123", "syaz123", "syaw123"};
    static String[] roles = {"Store Manager", "Product Staff", "Stock Staff", "Restock Staff", "Inventory Analyst"};

    public static String authenticate(Scanner sc) {
        System.out.println("\n==========================================");
        System.out.println("        GROCERY INVENTORY MANAGER");
        System.out.println("               STAFF LOGIN");
        System.out.println("==========================================");

        int attempts = 0;

        //loop smpai user bole login atau fail 3 kali attempt
        while (attempts < 3) {
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            //username dan password tak boleh empty
            if (u.equals("") || p.equals("")) {
                attempts++;
                System.out.println("[Error detected] username or password cannot be empty. attempt left: " + (3 - attempts));
                System.out.println();
                continue;
            }

           //guna linear search untuk sahkan credentials
            for (int i = 0; i < users.length; i++) {
                if (users[i].equalsIgnoreCase(u) && pass[i].equals(p)) {
                    System.out.println("\n\nLogin successful!");
                    System.out.println("Welcome, " + users[i] + " (" + roles[i] + ")");
                    return users[i] + " (" + roles[i] + ")";
                }
            }
            //salah isi credential deduct attempt
            attempts++;
            if (attempts < 3) {
                System.out.println("Wrong username or password. attempt left: " + (3 - attempts));
                System.out.println();
            }
        }

        System.out.println("\nToo many failed attempts. Exiting...");
        return null;
    }
}
