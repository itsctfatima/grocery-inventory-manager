public class ProductSearch {
    
    public static ProductNode searchById(ProductNode head, String id) {
        if (head == null || id == null) {
            return null;
        }
        
        String target = id.trim();
        if (target.isEmpty()) {
            return null;
        }
        
        ProductNode curr = head;
        while (curr != null) {
            if (curr.productID != null && curr.productID.trim().equalsIgnoreCase(target)){
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }
    
    public static ProductNode searchByName(ProductNode head, String name) {
        if (head == null || name == null) {
            return null;
        }
        String target = name.trim();
        if (target.isEmpty()) {
            return null;
        }
        ProductNode curr = head;
        while (curr != null) {
            if (curr.productName != null && curr.productName.trim().equalsIgnoreCase(target)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }
}
