/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.test.groceryinventorymanager;

/**
 *
 * @author Hazim
 */
public class StockTransaction {
    String transactionID;
    Product product;
    String transactionType;
    int quantity;
    int previousStock;
    String transactionDate;
    StockTransaction next;
    
    public StockTransaction(String transactionID, Product product, String transactionType, int quantity, int previousStock, String transactionDate){
        this.transactionID = transactionID;
        this.product = product;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.previousStock = previousStock;
        this.transactionDate = transactionDate;
        this.next = null;
    }
}
