
public class ProductSort {
    
    
    public static Product[] sortByName(Product head) {
        Product[] arr = copyToArray(head);
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j =0; j < arr.length - 1 - i; j++) {
                String nameA = (arr[j].productName == null) ? "" : arr[j].productName.trim();
                String nameB = (arr[j + 1].productName == null) ? "" : arr[j + 1].productName.trim();
                
                if (nameA.compareToIgnoreCase(nameB) > 0) {
                    Product temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        
        return arr;
    }
    //Bubble sort ascending by stockQuantity
    public static Product[] sortByQuantity(Product head) {
        Product[] arr = copyToArray(head);
        
        for (int i = 0; i < arr.length - 1; i++) {
            for(int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].stockQuantity > arr[j + 1].stockQuantity){
                    Product temp = arr[j];
                    arr[j] = arr[j+ 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
}
    
public static void displaySorted(Product[] a){
    if (a == null || a.length == 0) {
        System.out.println("\nInventory is empty.");
        return;
    }
    
    ProductLinkedList.printHeader();
    for (int i = 0; i < a.length; i++) {
        if (a[i] != null) {
            ProductLinkedList.printRow(a[i]);
        }
    }
}

private static Product[] copyToArray(Product head) {
    int count = 0;
    Product curr = head;
    while (curr != null) {
        count++;
        curr = curr.next;
    }
    
    Product[] arr = new Product[count];
    curr = head;
    int idx = 0;
    while (curr != null) {
        arr[idx] = curr;
        idx++;
        curr = curr.next;
    }
    
    return arr;
    }
}
