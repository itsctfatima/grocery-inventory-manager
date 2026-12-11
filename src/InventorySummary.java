public class InventorySummary {

    public static void displaySummary(ProductLinkedList list) {
        if (list == null || list.getHead() == null) {
            System.out.println("\nInventory is empty.");
            return;
        }

        int total = 0;
        int units = 0;
        double totalVal = 0;
        double priceSum = 0;
        int low = 0;
        int oos = 0;

        Product curr = list.getHead();
        Product maxP = curr;
        Product minP = curr;
        Product maxQty = curr;
        Product minQty = curr;

        while (curr != null) {
            total++;
            int q = curr.getStockQuantity();
            double p = curr.getPrice();

            units += q;
            priceSum += p;
            totalVal += p * q;

            if (q == 0) {
                oos++;
            }
            if (q <= 5) {
                low++;
            }

            if (p > maxP.getPrice()) {
                maxP = curr;
            }
            if (p < minP.getPrice()) {
                minP = curr;
            }
            if (q > maxQty.getStockQuantity()) {
                maxQty = curr;
            }
            if (q < minQty.getStockQuantity()) {
                minQty = curr;
            }

            curr = curr.getNext();
        }

        double avg = priceSum / total;

        System.out.println("\n========== INVENTORY SUMMARY ==========");
        System.out.println("Total Products: " + total);
        System.out.println("Total Stock Units: " + units);
        System.out.printf("Total Inventory Value: RM %.2f\n", totalVal);
        System.out.printf("Average Price: RM %.2f\n", avg);
        System.out.println("---------------------------------------");
        System.out.println("Low Stock (<= 5): " + low);
        System.out.println("Out of Stock: " + oos);
        System.out.println("---------------------------------------");
        System.out.printf("Most Expensive: %s (RM %.2f)\n", maxP.getProductName(), maxP.getPrice());
        System.out.printf("Cheapest: %s (RM %.2f)\n", minP.getProductName(), minP.getPrice());
        System.out.println("Highest Stock: " + maxQty.getProductName() + " (" + maxQty.getStockQuantity() + ")");
        System.out.println("Lowest Stock: " + minQty.getProductName() + " (" + minQty.getStockQuantity() + ")");
        System.out.println("=======================================");

        // category breakdown
        String[] cats = new String[total];
        int[] pCount = new int[total];
        int[] uCount = new int[total];
        double[] catVal = new double[total];
        int c = 0;

        curr = list.getHead();
        while (curr != null) {
            String cat = curr.getCategory();
            if (cat == null || cat.trim().isEmpty()) {
                cat = "Uncategorized";
            } else {
                cat = cat.trim();
            }

            int idx = -1;
            for (int i = 0; i < c; i++) {
                if (cats[i].equalsIgnoreCase(cat)) {
                    idx = i;
                    break;
                }
            }

            if (idx == -1) {
                cats[c] = cat;
                pCount[c] = 1;
                uCount[c] = curr.getStockQuantity();
                catVal[c] = curr.getPrice() * curr.getStockQuantity();
                c++;
            } else {
                pCount[idx]++;
                uCount[idx] += curr.getStockQuantity();
                catVal[idx] += curr.getPrice() * curr.getStockQuantity();
            }

            curr = curr.getNext();
        }

        System.out.println("\nCategory Breakdown:");
        for (int i = 0; i < c; i++) {
            System.out.printf("%s - Products: %d | Units: %d | Value: RM %.2f\n",
                    cats[i], pCount[i], uCount[i], catVal[i]);
        }

        // low stock list
        System.out.println("\nLow Stock Products (<= 5):");
        if (low == 0) {
            System.out.println("All products have enough stock.");
        } else {
            Product[] lowArr = new Product[low];
            int k = 0;
            curr = list.getHead();
            while (curr != null) {
                if (curr.getStockQuantity() <= 5) {
                    lowArr[k] = curr;
                    k++;
                }
                curr = curr.getNext();
            }
            ProductSort.displayProductTable(lowArr);
        }
    }
}