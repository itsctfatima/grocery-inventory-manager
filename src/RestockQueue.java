public class RestockQueue {
    RestockRequest front = null;
    RestockRequest rear = null;

    public void enqueue(String requestID, Product product, String supplierName, int requestQuantity, String requestDate) {
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        if (requestQuantity <= 0) {
            System.out.println("Invalid quantity. Request quantity must be greater than 0.");
            return;
        }

        RestockRequest newNode = new RestockRequest(requestID, product, supplierName, requestQuantity, requestDate, "Pending");

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println("Restock request " + requestID + " added to queue for " + product.productName + " (+" + requestQuantity + ").");
    }

    public void dequeue() {
        if (front == null) {
            System.out.println("Queue is empty. No pending restock requests to process.");
            return;
        }

        RestockRequest processed = front;
        processed.product.stockQuantity += processed.requestQuantity;
        processed.status = "Processed";

        front = front.next;
        if (front == null) {
            rear = null;
        }

        System.out.println("Processed Request ID : " + processed.requestID);
        System.out.println("Product              : " + processed.product.productID + " - " + processed.product.productName);
        System.out.println("Supplier             : " + processed.supplierName);
        System.out.println("Quantity Added       : +" + processed.requestQuantity);
        System.out.println("Updated Stock        : " + processed.product.stockQuantity);
        System.out.println("Status               : " + processed.status);
    }

    public void displayPendingRequests() {
        if (front == null) {
            System.out.println("No pending restock requests.");
            return;
        }

        System.out.println("\n--- PENDING RESTOCK REQUESTS (OLDEST TO NEWEST) ---");
        System.out.printf("%-10s %-10s %-20s %-18s %-8s %-12s %-10s\n",
                "Req ID", "Prod ID", "Product Name", "Supplier", "Qty", "Date", "Status");

        RestockRequest current = front;
        while (current != null) {
            System.out.printf("%-10s %-10s %-20s %-18s %-8d %-12s %-10s\n",
                    current.requestID,
                    current.product.productID,
                    current.product.productName,
                    current.supplierName,
                    current.requestQuantity,
                    current.requestDate,
                    current.status);
            current = current.next;
        }
    }

    public void displayLowStockProducts(Product head) {
        System.out.println("\n--- LOW-STOCK PRODUCTS (5 UNITS OR FEWER) ---");
        if (head == null) {
            System.out.println("No products in inventory.");
            return;
        }

        ProductLinkedList.printHeader();
        Product current = head;
        boolean found = false;
        while (current != null) {
            if (current.stockQuantity <= 5) {
                ProductLinkedList.printRow(current);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No low-stock products found.");
        }
    }

    public boolean hasPendingRequest(String productID) {
    if (productID == null || productID.trim().isEmpty()) {
        return false;
    }

    String target = productID.trim();
    RestockRequest current = front;
    while (current != null) {
        if (current.product != null && current.product.productID != null
                && current.product.productID.equalsIgnoreCase(target)) {
            return true;
        }
        current = current.next;
    }
    return false;
}
}