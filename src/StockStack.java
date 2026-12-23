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
        
        System.out.println("Manual history (newest first)");
        System.out.println("ID\tDate\t\tProduct\tName\tType\tQty\tbefore\tAfter");
        StockTransaction current = top;
        
        while (current != null){
            
            int after;
            
            //calculate stock qty after transaction
            if (current.transactionType.equals("IN")){
                after = current.previousStock + current.quantity;
            }else{
                after = current.previousStock - current.quantity;
            }
            
            //display
            System.out.println(current.transactionID + "\t"
                    + current.transactionDate + "\t"
                    + current.product.productID + "\t"
                    + current.product.productName + "\t"
                    + current.transactionType + "\t"
                    + current.quantity + "\t"
                    + current.previousStock + "\t"
                    + after);
            
            current = current.next;
        }
    }
}
