public class ProductSearch {

    //cari product by product ID guna linear search (case insensitive)
    public static Product searchById(Product head, String id) {
         //list atau search input yang kosong akan auto reject
        if (head == null || id == null) { 
            return null;
        }
        //reject ID kosong
        String target = id.trim();
        if (target.isEmpty()) {
            return null;
        }
        //traverse linked list from head until jumpe ID yang matching
        Product curr = head;
        while (curr != null) {
            if (curr.productID != null && curr.productID.trim().equalsIgnoreCase(target)){
                return curr;
            }
            curr = curr.next;
        }
        return null; //return null kalau tkde matching product ID
    }
    //cari first product by product name guna linear search (case insensitive)
    public static Product searchByName(Product head, String name) {
        if (head == null || name == null) {
            return null;
        }
        String target = name.trim();
        if (target.isEmpty()) {
            return null;
        }
        //traverse linked list sequentially until jumpe nama yang matching
        Product curr = head;
        while (curr != null) {
            if (curr.productName != null && curr.productName.trim().equalsIgnoreCase(target)) {
                return curr;
            }
            curr = curr.next;
        }
        return null; //return null kalau tkde nama yang matching
    }
}
