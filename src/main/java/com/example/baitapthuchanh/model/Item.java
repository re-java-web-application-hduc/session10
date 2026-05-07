package com.example.baitapthuchanh.model;

public class Item {
    private int id;
    private String name;
    private String image;
    private int quantity;
    private String type; // "EQUIPMENT" or "LAB"

    public Item() {}

    public Item(int id, String name, String image, int quantity, String type) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.quantity = quantity;
        this.type = type;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
