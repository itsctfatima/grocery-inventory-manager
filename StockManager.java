/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.test.groceryinventorymanager;

/**
 *
 * @author Hazim
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public class StockManager {
    private final ProductLinkedList inventory;
    private final StockStack stack;
    private long nextID = 1;
    static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/uuuu", Locale.ROOT). withResolverStyle(ResolverStyle.STRICT);
    
    public StockManager(ProductLinkedList inventory, StockStack stack){
        this.inventory = inventory;
        this.stack= stack;
    }
    
    //both of this op need real product positive quantity and valid date
    private Product checkInput(String id, int qty, String date){
        if (id == null || id.trim().isEmpty() || qty <= 0 || date == null){
            return null;
        }
        
        //check invalid date
        try {
            LocalDate.parse(date, DATE);
        } catch (DateTimeParseException error){
            return null;
        }
        return inventory.findById(id.trim());
    }
    
    //save the ori quantity before changing the product
    private void recordTransaction(Product p, String type, int qty, String date) {
        String code = String.format(Locale.ROOT, "T%03d", nextID);
        StockTransaction transaction = new StockTransaction(code, p, type, qty, p.stockQuantity, date);
        stack.push(transaction);
        nextID++;
    }
    
    public boolean stockIn(String id, int qty, String date){
        Product p = checkInput(id, qty, date);
        if (p == null){
            return false;
        }
        
        //check spaces
        if (qty > Integer.MAX_VALUE - p.stockQuantity){
            return false;
        }
        
        recordTransaction(p, "IN", qty, date);
        p.stockQuantity = p.stockQuantity + qty;
        return true;
    }
    
    public boolean stockOut(String id, int qty, String date){
        Product p = checkInput(id, qty, date);
        
        if (p == null || qty > p.stockQuantity) {
            return false;
        }
        
        recordTransaction(p, "OUT", qty, date);
        p.stockQuantity = p.stockQuantity -qty;
        return true;
    }
    
    public boolean undoTransaction(){
        StockTransaction latest = stack.peek();
        if (latest == null){
            return false;
        }
        
        //only the manual change..keep any restock later
        Product p = latest.product;
        int qty = latest.quantity;
        
        if ("IN".equals(latest.transactionType)){
            if (p.stockQuantity < qty){
                return false;
            }
            p.stockQuantity = p.stockQuantity - qty;
        }else if ("OUT".equals(latest.transactionType)){
            if (qty > Integer.MAX_VALUE - p.stockQuantity){
                return false;
            }
            p.stockQuantity = p.stockQuantity + qty;
        }else{
            return false;
        }
       
        //if fail the undo, so the history will not change
        stack.pop();
        return true;
    }
}
