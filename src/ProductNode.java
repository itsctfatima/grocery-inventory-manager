// Node class for the product linked list
public class ProductNode {

    // Product data
    String productID;
    String productName;
    String category;
    double price;
    int stockQuantity;
    String supplierName;

    // Pointer to the next node
    ProductNode next;

    // Constructor
    public ProductNode(String productID, String productName, String category, double price, int stockQuantity, String supplierName) {
        this.productID = productID;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.supplierName = supplierName;
        this.next = null;
    }
}
