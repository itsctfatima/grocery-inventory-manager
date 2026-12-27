// Node class for the restock queue
public class RestockNode {
    String requestID;
    ProductNode product;
    String supplierName;
    int requestQuantity;
    String requestDate;
    String status;
    RestockNode next;

    public RestockNode(String requestID, ProductNode product, String supplierName, int requestQuantity, String requestDate, String status) {
        this.requestID = requestID;
        this.product = product;
        this.supplierName = supplierName;
        this.requestQuantity = requestQuantity;
        this.requestDate = requestDate;
        this.status = status;
        this.next = null;
    }
}