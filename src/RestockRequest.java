
public class RestockRequest {
    String requestID;
    Product product;
    String supplierName;
    int requestQuantity;
    String requestDate;
    String status;
    RestockRequest next;

    public RestockRequest(String requestID, Product product, String supplierName, int requestQuantity, String requestDate, String status) {
        this.requestID = requestID;
        this.product = product;
        this.supplierName = supplierName;
        this.requestQuantity = requestQuantity;
        this.requestDate = requestDate;
        this.status = status;
        this.next = null;
    }
}