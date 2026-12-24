//Siti Fatima's


//declare class Linked List
public class ProductLinkedList {

	//private so takboleh ditukar oleh pihak unauthorized
	private Product head;

	// constructor: List kosong
	public ProductLinkedList(){
	this.head = null;
	}

	//return head for modul lain
	public Product getHead() {
		return head;
	}

	//1. Add product at the end of the list (AFTER SUCCESS)
	public boolean addProduct(Product p){
		if (p == null){
			return false;
		}

		// tolak kalau tak isi mende
		if (isBlank(p.productID) || isBlank(p.productName) || isBlank(p.category) || isBlank(p.supplierName)){
			return false;
		}

		// harga mesti nombor sah bukan negative atau infinity
		if (Double.isNaN(p.price) || Double.isInfinite(p.price) || p.price <= 0){
			return false;
		}

		//stock awal takle negatif
		if (p.stockQuantity <0){
			return false;
		}

		//kalau jumpa duplicate id, retun false!!!!
		if (findById(p.productID) != null){
			return false;
		}
		
		//node yang baru masuk kat hujung = null
		p.next=null;

		
		//kalau senarai masih kosong, node yang baru masuk terus jadi head
		if (head == null){
		head = p;
		return true;
		}

		
		Product current = head;

		//bila list dah ada and masih ada number, dia akan jadi current.next
		while (current.next != null) {
			current = current.next;
		}

		//sambungkan node last ke object product baru iaitu p
		current.next = p;
		return true;
	}


	//display dalam bentuk jadual
	public void displayProducts() {

		if (head == null) {
			System.out.println("No products in inventory. ");
			return;
		}

		printHeader(); //ada function dia kat bawah

		Product current = head;
		while (current != null) {
			printRow(current); // cetak je selagi ada node
			current = current.next; // go to next mode sampaii habis
		}
	}

	//update maklumat product ko
	public boolean updateProduct(String id, String name, String category, double price, String supplier) {

		if (isBlank(id) || isBlank(name) || isBlank(category) || isBlank(supplier)) {
			return false;
		}
		if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0){
			return false;
		}
		
		// cari targeted product
		Product target = findById(id);
		if (target == null){
			return false;
		}

		//update and trim bende kosong hujung tu if ada la
		target.productName = name.trim();
		target.category = category.trim();
		target.price = price;
		target.supplierName = supplier.trim();
		return true;

	}

        
	//padam node based on id
	public boolean deleteProduct(String id) {
    		if (isBlank(id) || head == null) {
       	 		return false;
    		}

    	String targetId = id.trim();

    		// Case: nod yang nak dipadam ialah head
    		if (head.productID != null && head.productID.equalsIgnoreCase(targetId)) {
        		head = head.next;
        		return true;
    		}

    	Product prev = head;
    	Product current = head.next;
    	while (current != null) {
        	if (current.productID != null && current.productID.equalsIgnoreCase(targetId)) {
            		prev.next = current.next;
            	return true;
        	}
        	prev = current;
        	current = current.next;
    	}

    		return false; // id not found
	}

        // cari product dengan reuse method ProductSearch
	public Product findById(String id) {
		if (isBlank(id) || head == null) {
			return null;
		}
		return ProductSearch.searchById(head, id.trim());
	}
        
	// Layout header so that all keluar sama
	public static void printHeader() {
		System.out.printf("\n %-8s | %-22s | %-15s | %10s | %5s | %-18s%n", "ID", "Name", "Category", "Price (RM)", "Stock", "Supplier");
					System.out.println("-------------------------------------------------------------------------------------------------------\n");
	}

	//print all so that semua keluar 
	public static void printRow(Product p){
		if (p == null){
			return;
		}
		
		System.out.printf("%-8s | %-22s | %-15s | %10.2f | %5d | %-18s%n",
			p.productID, p.productName, p.category, p.price, p.stockQuantity, p.supplierName);
	}
	
	//to check if string null or ada space je
	private boolean isBlank(String value){
		return value == null || value.trim().isEmpty();
	}
}