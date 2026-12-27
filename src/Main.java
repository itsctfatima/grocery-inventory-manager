import java.util.Scanner;

public class Main {
    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static double readDouble(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid price. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Login
        String loggedInUser = LoginManager.authenticate(input);
        if (loggedInUser == null) {
            input.close();
            return;
        }

        // 2. Create inventory, stack, queue & data awal
        ProductLinkedList inventory = new ProductLinkedList();
        inventory.addProduct(new ProductNode("P001", "Fresh Milk", "Dairy", 7.50, 12, "FarmCo"));
        inventory.addProduct(new ProductNode("P002", "Brown Rice", "Grains", 14.90, 4, "PadiMas"));
        inventory.addProduct(new ProductNode("P003", "Eggs Grade A", "Dairy", 11.20, 20, "LadangKu"));

        StockStack stockStack = new StockStack();
        StockManager stockManager = new StockManager(inventory, stockStack);
        RestockQueue restockQueue = new RestockQueue();

        int choice = -1;
        do {
            System.out.println("\n\n===================================");
            System.out.println("     GROCERY INVENTORY MANAGER     ");
            System.out.println("===================================\n");
            System.out.println("--- PRODUCT MANAGEMENT ---");
            System.out.println("[1] Add product");
            System.out.println("[2] Display product");
            System.out.println("[3] Update product");
            System.out.println("[4] Delete product\n");
            System.out.println("--- STOCK MANAGEMENT ---");
            System.out.println("[5] Stock in");
            System.out.println("[6] Stock out");
            System.out.println("[7] Undo last transaction");
            System.out.println("[8] View transaction history\n");
            System.out.println("--- RESTOCK MANAGEMENT ---");
            System.out.println("[9] Add restock request");
            System.out.println("[10] Process next restock");
            System.out.println("[11] View pending requests");
            System.out.println("[12] View low-stock products\n");
            System.out.println("--- INVENTORY ANALYSIS ---");
            System.out.println("[13] Search product (ID / Name)");
            System.out.println("[14] Sort products (Name / Quantity)");
            System.out.println("[15] Inventory summary\n");
            System.out.println("[0] Exit");
            System.out.println("====================================");

            choice = readInt(input, "Choice: ");

            switch (choice) {
                case 1: {
                    inventory.displayProducts();
                    System.out.print("\nID: ");
                    String id = input.nextLine().trim();
                    System.out.print("Name: ");
                    String name = input.nextLine().trim();
                    System.out.print("Category: ");
                    String cat = input.nextLine().trim();
                    double price = readDouble(input, "Price: ");
                    int qty = readInt(input, "Stock: ");
                    System.out.print("Supplier: ");
                    String sup = input.nextLine().trim();

                    boolean added = inventory.addProduct(new ProductNode(id, name, cat, price, qty, sup));
                    System.out.println(added ? "Product added." : "Failed to add (duplicate/invalid).");
                    break;
                }

                case 2:
                    inventory.displayProducts();
                    break;

                case 3: {
                    inventory.displayProducts();
                    System.out.print("\nTarget ID: ");
                    String uid = input.nextLine().trim();
                    System.out.print("New Name: ");
                    String uname = input.nextLine().trim();
                    System.out.print("New Category: ");
                    String ucat = input.nextLine().trim();
                    double uprice = readDouble(input, "New Price: ");
                    System.out.print("New Supplier: ");
                    String usup = input.nextLine().trim();

                    boolean updated = inventory.updateProduct(uid, uname, ucat, uprice, usup);
                    System.out.println(updated ? "Updated." : "Update failed.");
                    break;
                }

                case 4: {
                    inventory.displayProducts();
                    System.out.print("\nTarget ID to delete: ");
                    String did = input.nextLine().trim();
                    ProductNode target = inventory.findById(did);
                    if (target == null) {
                        System.out.println("Product not found.");
                    } else if (restockQueue.hasPendingRequest(did)) {
                        System.out.println("Cannot delete: product has a pending restock request.");
                    } else if (stockStack.hasTransaction(target)) {
                        System.out.println("Cannot delete: product has transaction history.");
                    } else {
                        inventory.deleteProduct(did);
                        System.out.println("Deleted.");
                    }
                    break;
                }

                case 5: {
                    inventory.displayProducts();
                    System.out.print("\nProduct ID: ");
                    String pid = input.nextLine().trim();
                    int inQty = readInt(input, "Quantity to add: ");
                    System.out.print("Date (dd/MM/yyyy): ");
                    String date = input.nextLine().trim();
                    boolean ok = stockManager.stockIn(pid, inQty, date);
                    System.out.println(ok ? "Stock IN recorded." : "Stock IN failed.");
                    break;
                }

                case 6: {
                    inventory.displayProducts();
                    System.out.print("\nProduct ID: ");
                    String pid = input.nextLine().trim();
                    int outQty = readInt(input, "Quantity to remove: ");
                    System.out.print("Date (dd/MM/yyyy): ");
                    String date = input.nextLine().trim();
                    boolean ok = stockManager.stockOut(pid, outQty, date);
                    System.out.println(ok ? "Stock OUT recorded." : "Stock OUT failed.");
                    break;
                }

                case 7:
                    inventory.displayProducts();
                    System.out.println(stockManager.undoTransaction() ? "Undone." : "Nothing to undo.");
                    break;

                case 8:
                    stockStack.displayHistory();
                    break;

                case 9: {
                    System.out.print("\nRequest ID: ");
                    String reqId = input.nextLine().trim();
                    System.out.print("Product ID: ");
                    String pid = input.nextLine().trim();
                    ProductNode target = inventory.findById(pid);
                    System.out.print("Supplier: ");
                    String sup = input.nextLine().trim();
                    int reqQty = readInt(input, "Quantity: ");
                    System.out.print("Date (dd/MM/yyyy): ");
                    String date = input.nextLine().trim();
                    restockQueue.enqueue(reqId, target, sup, reqQty, date);
                    break;
                }

                case 10:
                    restockQueue.dequeue();
                    break;

                case 11:
                    restockQueue.displayPendingRequests();
                    break;

                case 12:
                    restockQueue.displayLowStockProducts(inventory.getHead());
                    break;

                case 13: {
                    System.out.print("\nSearch by (1) ID or (2) Name: ");
                    String mode = input.nextLine().trim();
                    System.out.print("Keyword: ");
                    String key = input.nextLine().trim();

                    ProductNode found = mode.equals("2")
                            ? ProductSearch.searchByName(inventory.getHead(), key)
                            : ProductSearch.searchById(inventory.getHead(), key);

                    if (found == null) {
                        System.out.println("Not found.");
                    } else {
                        ProductLinkedList.printHeader();
                        ProductLinkedList.printRow(found);
                    }
                    break;
                }

                case 14: {
                    System.out.print("\nSort by (1) Name or (2) Quantity: ");
                    String smode = input.nextLine().trim();
                    ProductNode[] sorted = smode.equals("2")
                            ? ProductSort.sortByQuantity(inventory.getHead())
                            : ProductSort.sortByName(inventory.getHead());
                    ProductSort.displaySorted(sorted);
                    break;
                }

                case 15:
                    InventorySummary.displaySummary(inventory.getHead());
                    break;

                case 0:
                    System.out.println("\nExiting...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);

        input.close();
    }
}