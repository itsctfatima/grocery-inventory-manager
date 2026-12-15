//Siti Fatima' 
//declare class Linked List
public class ProductLinkedList {
	private Product head;

	public ProductLinkedList(){
	this.head = null;
	}

	//1. Add product at the end of the list
	public boolean addProduct(product p){
		if (p == null){
			return false;
		}
		if (isBlank(p.productID) || isBlank(p.productName) || isBlank(p.category) || isBlank(p.supplierName)){
			return false;
		}
		if (Double.isNaN(p.price) || Double.isInfinite(p.price) || p.price <= 0){
			return false;
		}
		if (p.stockQuantity <0){
			return false;
		}
		if (findByID(p.productID) != null){
			return true;
		}
		
		p.next
	}
}