//declare class Product
public class Product { 
	String productID; 
	String productName;
	String category;
	double price;
	int stockQuantity;
	String supplierName;
	Product next;	

//Constructor
	public Product(String productId, String name, String category, double price, int quantity) {
	this.productId = productID;
	this.productName = productName;
	this.category = category;
	this.price = price;
	this.stockQuantity = stockQuantity;
	this.supplierName = supplierName;
	this.next = null;
}


