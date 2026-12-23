public class StockTransaction {
    String transactionID;
    Product product;
    String transactionType;
    int quantity;
    int previousStock;
    String transactionDate;
    StockTransaction next;
    
    public StockTransaction(String transactionID, Product product, String transactionType, int quantity, int previousStock, String transactionDate){
        this.transactionID = transactionID;
        this.product = product;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.previousStock = previousStock;
        this.transactionDate = transactionDate;
        this.next = null;
    }
}
