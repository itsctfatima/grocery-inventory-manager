// Node class for the stock transaction stack
public class TransactionNode {
    String transactionID;
    ProductNode product;
    String transactionType;
    int quantity;
    int previousStock;
    String transactionDate;
    TransactionNode next;
    
    public TransactionNode(String transactionID, ProductNode product, String transactionType, int quantity, int previousStock, String transactionDate){
        this.transactionID = transactionID;
        this.product = product;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.previousStock = previousStock;
        this.transactionDate = transactionDate;
        this.next = null;
    }
}
