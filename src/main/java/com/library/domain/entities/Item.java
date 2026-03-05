package com.library.domain.entities;

public abstract class Item {

    protected String itemId;
    protected String title;

    protected Item(String itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public abstract String getType();

    public void displayInfo() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Title: " + title);
        System.out.println("Type: " + getType());
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }
}
