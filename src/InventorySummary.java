public class InventorySummary {
    
    public static void displaySummary(Product head) {
        // Stop early if there are no products in the list yet
        if (head == null) {
            System.out.println("\nInventory is empty.");
            return;
        }
        
        int total = 0;
        int units = 0; 
        double totalVal = 0.0;
        double priceSum = 0.0;
        int low = 0;
        int oos = 0;
        
        // Start by assuming the first product is both the highest and lowest
        Product curr = head;
        Product maxP = curr;
        Product minP = curr;
        Product maxQty = curr;
        Product minQty = curr;

        // Go through every product once to get totals, low stock (5 or less), and highest/lowest items
        while (curr != null) {
            total++;
            int q = curr.stockQuantity;
            double p = curr.price;
            
            units += q;
            priceSum += p;
            totalVal += p * q;
            
            if (q == 0){
                oos++;
            }
            if (q <= 5) {
                low++;
            }
            if (p > maxP.price) {
                maxP = curr;
            }
            if  (p < minP.price) {
                minP = curr;
            }
            if (q > maxQty.stockQuantity) {
                maxQty = curr;
            }
            if (q < minQty.stockQuantity){
                minQty = curr;
            }
            curr = curr.next;
    }
    double avg = priceSum / total;
    
    System.out.println("\n========== INVENTORY SUMMARY ==========");
    System.out.println("Total Products       : " + total);
    System.out.println("Total Stock Units    : "+ units);
    System.out.printf("Total Inventory Value : RM %.2f%n", totalVal);
    System.out.printf("Average Price         : RM %.2f%n", avg);
    System.out.println("--------------------------------------------");
    System.out.println("Low Stock (<= 5)     : " + low);
    System.out.println("Out of Stock         : " + oos);
    System.out.println("--------------------------------------------");
    System.out.printf("Most Expensive        : %s (RM %.2f)%n", maxP.productName, maxP.price);
    System.out.printf("Cheapest              : %s (RM %.2f)%n", minP.productName, minP.price);
    System.out.println("Highest Stock         : " + maxQty.productName + " (" + maxQty.stockQuantity + ")");
    System.out.println("Lowest Stock          : " + minQty.productName + " (" + minQty.stockQuantity + ")");
    System.out.println("============================================");

    // Keep 4 arrays at the same index to group totals by category without using a HashMap
    String[] cats = new String[total];
    int[] pCount = new int[total];
    int[] uCount = new int[total];
    double[] catVal = new double[total];
    int c = 0;
    
    curr = head;
    while (curr != null) {
        // Put products with no category under "Uncategorized"
        String cat = curr.category;
        if (cat == null || cat.trim().isEmpty()) {
            cat = "Uncategorized";
        }else{
            cat = cat.trim();
        }

        // Look for this category in the array first (ignores uppercase/lowercase)
        int idx = -1;
        for (int i = 0; i < c; i++){
            if (cats[i].equalsIgnoreCase(cat)) {
                idx = i;
                break;
            }
        }
        // If not found yet, add it to a new slot; otherwise add onto its existing totals
        if (idx == -1) {
            cats[c] = cat;
            pCount[c] = 1;
            uCount[c] = curr.stockQuantity;
            catVal[c] = curr.price * curr.stockQuantity;
            c++;
        }else{
            pCount[idx]++;
            uCount[idx] += curr.stockQuantity;
            catVal[idx] += curr.price * curr.stockQuantity;
        }
        curr = curr.next;
    }
    System.out.println("\nCategory Breakdown");
    for (int i = 0; i < c; i++) {
        System.out.printf("%s - Products: %d | Units: %d | Value: RM %.2f%n", cats[i], pCount[i], uCount[i], catVal[i]);
    }
    
    System.out.println("\nLow Stock Products (<= 5):");
    if (low == 0){
        System.out.println("All products have enough stock.");
    }else{
        // Reuse the shared table layout from ProductLinkedList so the output matches the rest of the app
        ProductLinkedList.printHeader();
        curr = head;
        while (curr != null) {
            if (curr.stockQuantity <= 5) {
                ProductLinkedList.printRow(curr);
            }
            curr = curr.next;
        }
      }
   }
}
