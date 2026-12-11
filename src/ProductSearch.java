import java.util.*;

public class ProductSearch {

    public static void searchMenu(ProductLinkedList list, Scanner sc) {
        if (list == null || list.getHead() == null) {
            System.out.println("\nInventory is empty.");
            return;
        }

        int sel;
        do {
            System.out.print("\n=== Search Product ===\n[1] Search by ID\n[2] Search by Name\n[0] Back\n> ");
            sel = ProductSort.readIntInput(sc);

            if (sel == 0) {
                break;
            }
            if (sel != 1 && sel != 2) {
                System.out.println("Invalid choice.");
                continue;
            }

            System.out.print(sel == 1 ? "\nProduct ID: " : "\nProduct Name: ");
            String q = sc.nextLine().trim();
            if (q.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            // count how many matched
            int n = 0;
            Product temp = list.getHead();
            while (temp != null) {
                if (sel == 1 && temp.getProductID() != null
                        && temp.getProductID().equalsIgnoreCase(q)) {
                    n = 1;
                    break;
                }
                if (sel == 2 && temp.getProductName() != null
                        && temp.getProductName().toLowerCase().contains(q.toLowerCase())) {
                    n++;
                }
                temp = temp.getNext();
            }

            if (n == 0) {
                System.out.println("No product found.");
                continue;
            }

            // store matched products
            Product[] matches = new Product[n];
            int pos = 0;
            temp = list.getHead();
            while (temp != null && pos < n) {
                if (sel == 1 && temp.getProductID() != null
                        && temp.getProductID().equalsIgnoreCase(q)) {
                    matches[pos++] = temp;
                } else if (sel == 2 && temp.getProductName() != null
                        && temp.getProductName().toLowerCase().contains(q.toLowerCase())) {
                    matches[pos++] = temp;
                }
                temp = temp.getNext();
            }

            if (sel == 2) {
                System.out.println("\nFound " + n + " product(s):");
                ProductSort.displayProductTable(matches);
            }

            if (sel == 1 || n == 1) {
                Product p = matches[0];
                System.out.printf("\n------------------------\nID       : %s\nName     : %s\nCategory : %s\nPrice    : RM %.2f\nStock    : %d\nTotal    : RM %.2f\nSupplier : %s\n------------------------\n",
                        p.getProductID(), p.getProductName(), p.getCategory(),
                        p.getPrice(), p.getStockQuantity(), p.getPrice() * p.getStockQuantity(),
                        p.getSupplierName());
            }
        } while (sel != 0);
    }
}