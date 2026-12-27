
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Login
        String loggedInUser = LoginManager.authenticate(input);
        if (loggedInUser == null) {
            input.close();
            return;
        }

        // 2. Create inventory & data awal
        ProductLinkedList inventory = new ProductLinkedList();
        inventory.addProduct(new Product("P001", "Fresh Milk", "Dairy", 7.50, 12, "FarmCo"));
        inventory.addProduct(new Product("P002", "Brown Rice", "Grains", 14.90, 4, "PadiMas"));
        inventory.addProduct(new Product("P003", "Eggs Grade A", "Dairy", 11.20, 20, "LadangKu"));

        int choice = -1;
        do {
            System.out.println("\n=== GROCERY INVENTORY MANAGER ===");
            System.out.println("[1] Add product");
            System.out.println("[2] Display products");
            System.out.println("[3] Update product");
            System.out.println("[4] Delete product");
            System.out.println("[5] Search product (ID / Name)");
            System.out.println("[6] Sort products (Name / Quantity)");
            System.out.println("[7] Inventory summary");
            System.out.println("[0] Exit");
	    System.out.println("====================================");
            System.out.print("Choice: ");

           	try {
    			choice = Integer.parseInt(input.nextLine().trim());
		} catch (NumberFormatException e) { // kalau dia type abc ke apa ke
   		 System.out.println("Invalid input.");
   			 continue;
		}

            switch (choice) {
                case 1:
		    inventory.displayProducts();
                    System.out.print("\nID: ");
                    String id = input.nextLine();
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Category: ");
                    String cat = input.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(input.nextLine());
                    System.out.print("Stock: ");
                    int qty = Integer.parseInt(input.nextLine());
                    System.out.print("Supplier: ");
                    String sup = input.nextLine();

                    boolean added = inventory.addProduct(new Product(id, name, cat, price, qty, sup));
                    System.out.println(added ? "Product added." : "Failed to add (duplicate/invalid).");
                    break;

                case 2:
                    inventory.displayProducts();
                    break;

                case 3:

                    inventory.displayProducts();
                    System.out.print("\nTarget ID: ");
                    String uid = input.nextLine();
                    System.out.print("New Name: ");
                    String uname = input.nextLine();
                    System.out.print("New Category: ");
                    String ucat = input.nextLine();
                    System.out.print("New Price: ");
                    double uprice = Double.parseDouble(input.nextLine());
                    System.out.print("New Supplier: ");
                    String usup = input.nextLine();

                    boolean updated = inventory.updateProduct(uid, uname, ucat, uprice, usup);
                    System.out.println(updated ? "Updated." : "Update failed.");
                    break;

                case 4:

                    inventory.displayProducts();
                    System.out.print("\nTarget ID to delete: ");
                    String did = input.nextLine();
                    boolean deleted = inventory.deleteProduct(did);
                    System.out.println(deleted ? "Deleted." : "Delete failed.");
                    break;

                case 5:
                    System.out.print("Search by (1) ID or (2) Name: ");
                    String mode = input.nextLine().trim();
                    System.out.print("Keyword: ");
                    String key = input.nextLine();

                    Product found = mode.equals("2")
                            ? ProductSearch.searchByName(inventory.getHead(), key)
                            : ProductSearch.searchById(inventory.getHead(), key);

                    if (found == null) {
                        System.out.println("Not found.");
                    } else {
                        ProductLinkedList.printHeader();
                        ProductLinkedList.printRow(found);
                    }
                    break;

                case 6:
                    System.out.print("Sort by (1) Name or (2) Quantity: ");
                    String smode = input.nextLine().trim();
                    Product[] sorted = smode.equals("2")
                            ? ProductSort.sortByQuantity(inventory.getHead())
                            : ProductSort.sortByName(inventory.getHead());
                    ProductSort.displaySorted(sorted);
                    break;

                case 7:
                    InventorySummary.displaySummary(inventory.getHead());
                    break;

                case 0:
                    System.out.println("\nExiting...");
                    break;

                default:
                    System.out.println("Invalid option.\n"); // type nombor selain 0-7
            }
        } while (choice != 0); // looping selagi user tak enter 0 ye kawan kawan

        input.close();
    }
}
