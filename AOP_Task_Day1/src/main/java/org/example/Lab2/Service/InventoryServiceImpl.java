package org.example.Lab2.Service;

import org.example.Lab2.Interfaces.InventoryService;

public class InventoryServiceImpl implements InventoryService {
    @Override
    public int checkStock(String sku) {
        IO.println("Hello I am Checking The Stock...");
        return 0;
    }

    @Override
    public void reserveStock(String sku, int qty) {
        IO.println("Hello I am Reserving The Stock...");
        if(qty>100)
            throw new IllegalStateException();
    }
}
