import java.util.*;

public class ProductSort {

    public static void sortMenu(ProductLinkedList list, Scanner sc) {
        if (list == null || list.getHead() == null) {
            System.out.println("\nInventory is empty.");
            return;
        }

        while (true) {
            System.out.println("\n========== SORT PRODUCTS ==========");
            System.out.println("1. Sort by Name");
            System.out.println("2. Sort by Price");
            System.out.println("3. Sort by Stock");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            int ch = readIntInput(sc);
            if (ch == 0) {
                break;
            }
            if (ch < 1 || ch > 3) {
                System.out.println("Invalid choice.");
                continue;
            }

            System.out.println("\n1. Ascending");
            System.out.println("2. Descending");
            System.out.print("Order: ");

            int ord = readIntInput(sc);
            if (ord != 1 && ord != 2) {
                System.out.println("Invalid order, using Ascending.");
                ord = 1;
            }

            // copy linked list to array
            int count = 0;
            Product curr = list.getHead();
            while (curr != null) {
                count++;
                curr = curr.getNext();
            }

            Product[] arr = new Product[count];
            curr = list.getHead();
            int idx = 0;
            while (curr != null) {
                arr[idx] = curr;
                idx++;
                curr = curr.getNext();
            }

            // bubble sort
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    boolean swap = false;

                    if (ch == 1) {
                        String nameA = arr[j].getProductName() == null ? "" : arr[j].getProductName();
                        String nameB = arr[j + 1].getProductName() == null ? "" : arr[j + 1].getProductName();
                        int cmp = nameA.compareToIgnoreCase(nameB);
                        if ((ord == 1 && cmp > 0) || (ord == 2 && cmp < 0)) {
                            swap = true;
                        }
                    } else if (ch == 2) {
                        if ((ord == 1 && arr[j].getPrice() > arr[j + 1].getPrice())
                                || (ord == 2 && arr[j].getPrice() < arr[j + 1].getPrice())) {
                            swap = true;
                        }
                    } else if (ch == 3) {
                        if ((ord == 1 && arr[j].getStockQuantity() > arr[j + 1].getStockQuantity())
                                || (ord == 2 && arr[j].getStockQuantity() < arr[j + 1].getStockQuantity())) {
                            swap = true;
                        }
                    }

                    if (swap) {
                        Product temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }

            System.out.println("\nSorted Products:");
            displayProductTable(arr);
        }
    }

    public static void displayProductTable(Product[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("No products to display.");
            return;
        }

        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.printf("%-8s %-22s %-14s %10s %8s %-20s%n",
                "ID", "Name", "Category", "Price(RM)", "Stock", "Supplier");
        System.out.println("-----------------------------------------------------------------------------------------------");

        for (Product p : arr) {
            if (p != null) {
                System.out.printf("%-8s %-22s %-14s %10.2f %8d %-20s%n",
                        p.getProductID(),
                        p.getProductName(),
                        p.getCategory(),
                        p.getPrice(),
                        p.getStockQuantity(),
                        p.getSupplierName());
            }
        }
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    public static int readIntInput(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}