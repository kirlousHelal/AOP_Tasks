package org.example.Lab2.Interfaces;

public interface InventoryService {
    public int checkStock(String sku);

    public void reserveStock(String sku,int qty);
}
