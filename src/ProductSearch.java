
public class ProductSearch {
    
    public static Product searchById(Product head, String id) {
        if (head == null || id == null) {
            return null;
        }
        
        String target = id.trim();
        if (target.isEmpty()) {
            return null;
        }
        
        Product curr = head;
        while (curr != null) {
            if (curr.productID != null && curr.productID.trim().equalsIgnoreCase(target)){
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }
    
    public static Product searchByName(Product head, String name) {
        if (head == null || name == null) {
            return null;
        }
        String target = name.trim();
        if (target.isEmpty()) {
            return null;
        }
        Product curr = head;
        while (curr != null) {
            if (curr.productName != null && curr.productName.trim().equalsIgnoreCase(target)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }
}
