//declare class Product
 public class Product { 
	
	//declare VARIABLE dalam class product bro
	String productID; 
	String productName;
	String category;
	double price;
	int stockQuantity;
	String supplierName;

	//refer node nextnye
	Product next;	

//Constructor
	public Product(String productID, String productName, String category, double price, int stockQuantity, String supplierName) {
	this.productID = productID;
	this.productName = productName;
	this.category = category;
	this.price = price;
	this.stockQuantity = stockQuantity;
	this.supplierName = supplierName;
	this.next = null;
}
}


