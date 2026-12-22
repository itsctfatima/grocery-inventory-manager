package Restock;

public class RestockRequest {
    String requestId;
    String itemCode;
    String itemName;
    String supplierName;
    int quantityToAdd;
    RestockRequest next;

    public RestockRequest(String requestId, String itemCode, String itemName, String supplierName, int quantityToAdd) {
        this.requestId = requestId;
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.supplierName = supplierName;
        this.quantityToAdd = quantityToAdd;
        this.next = null;
    }
}
