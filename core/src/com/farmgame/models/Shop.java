package com.farmgame.models;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    private List<HouseItem> availableItems;
    private List<HouseItem> purchasedItems;

    public Shop() {
        availableItems = new ArrayList<>();
        purchasedItems = new ArrayList<>();

        // Add some sample house items
        availableItems.add(new HouseItem("Wooden Chair", 50, "A simple wooden chair"));
        availableItems.add(new HouseItem("Small Table", 100, "A small dining table"));
        availableItems.add(new HouseItem("Painting", 150, "A beautiful landscape painting"));
        availableItems.add(new HouseItem("Bookshelf", 200, "A sturdy bookshelf"));
        availableItems.add(new HouseItem("Cozy Bed", 300, "A comfortable bed"));
        availableItems.add(new HouseItem("Grand Piano", 500, "An elegant grand piano"));
    }

    public boolean purchase(HouseItem item, Player player) {
        if (player.spendPoints(item.getCost())) {
            purchasedItems.add(item);
            return true;
        }
        return false;
    }

    public List<HouseItem> getAvailableItems() {
        return availableItems;
    }

    public List<HouseItem> getPurchasedItems() {
        return purchasedItems;
    }
}
