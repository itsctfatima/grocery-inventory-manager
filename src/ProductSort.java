public class ProductSort {
    
    // Bubble sort products in ascending alphabetical order (A-Z) by productName
    public static Product[] sortByName(Product head) {
        // Copy node references into an array so original linked list stays unchanged
        Product[] arr = copyToArray(head);

        //compare adjacent product name and swap reference when out of order
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j =0; j < arr.length - 1 - i; j++) {
                String nameA = (arr[j].productName == null) ? "" : arr[j].productName.trim();
                String nameB = (arr[j + 1].productName == null) ? "" : arr[j + 1].productName.trim();
                
                if (nameA.compareToIgnoreCase(nameB) > 0) {
                    //Swap adjacent product references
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
        // Copy node references into an array to preserve original linked list order
        Product[] arr = copyToArray(head);

        // Compare adjacent stock quantities and swap references when out of order
        for (int i = 0; i < arr.length - 1; i++) {
            for(int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].stockQuantity > arr[j + 1].stockQuantity){
                    //Swap adjacent product references
                    Product temp = arr[j];
                    arr[j] = arr[j+ 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
}

// Display sorted product array using shared table header and row methods
public static void displaySorted(Product[] a){
    if (a == null || a.length == 0) {
        System.out.println("\nInventory is empty.");
        return;
    }

    // Print formatted product table
    ProductLinkedList.printHeader();
    for (int i = 0; i < a.length; i++) {
        if (a[i] != null) {
            ProductLinkedList.printRow(a[i]);
        }
    }
}

// Helper method to copy linked list node references into a temporary array
private static Product[] copyToArray(Product head) {
    // First pass: count total nodes in the linked list
    int count = 0;
    Product curr = head;
    while (curr != null) {
        count++;
        curr = curr.next;
    }

    // Second pass: store each Product node reference into the array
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
