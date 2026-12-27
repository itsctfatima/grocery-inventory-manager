
public class StockStack {
    private StockTransaction top;

    //create an empty stack
    public StockStack(){
        top = null;
    }
    //checking
    public boolean isEmpty(){
        return top == null;
    }
    
    //push a new transaction to the stack
    public void push(StockTransaction t){
        if (t == null){
            return;
        }
        t.next = top;
        top = t;
    }
    
    public StockTransaction peek() {
        return top;
    }

    //remove and return the latest transaction
    public StockTransaction pop() {
        if (isEmpty()){
            return null;
        }
        StockTransaction removed = top;
        top = top.next;
        removed.next = null;
        return removed;
    }
    //checkig
    public boolean hasTransaction(Product p){
        StockTransaction current = top;
        while (current != null) {
            if (current.product == p){
                return true;
            }
            current = current.next;
        }
        return false;
    }

    //display
    public void displayHistory() {
    if (isEmpty()) {
        System.out.println("No manual transaction to undo");
        return;
    }

    System.out.println("\n\nManual history (newest first)");
    System.out.println("-------------------------------------------------------------------------------");
    System.out.printf("%-6s | %-12s | %-8s | %-20s | %-6s | %-5s | %-7s | %-7s%n",
            "ID", "Date", "Product", "Name", "Type", "Qty", "Before", "After");
    System.out.println("-------------------------------------------------------------------------------");

    StockTransaction current = top;
    while (current != null) {
        int after = current.transactionType.equals("IN")
                ? current.previousStock + current.quantity
                : current.previousStock - current.quantity;

        String prodId = (current.product != null && current.product.productID != null)
                ? current.product.productID : "-";
        String prodName = (current.product != null && current.product.productName != null)
                ? current.product.productName : "-";

        System.out.printf("%-6s | %-12s | %-8s | %-20s | %-6s | %-5d | %-7d | %-7d%n",
                current.transactionID,
                current.transactionDate,
                prodId,
                prodName,
                current.transactionType,
                current.quantity,
                current.previousStock,
                after);

        current = current.next;
    }
}
}
