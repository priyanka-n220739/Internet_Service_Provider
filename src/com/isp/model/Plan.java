package com.isp.model;

public class Plan {
    private int id;
    private String name;
    private String speed;
    private double price;

    public Plan() {}

    public Plan(int id, String name, String speed, double price) {
        this.id = id;
        this.name = name;
        this.speed = speed;
        this.price = price;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpeed() { return speed; }
    public void setSpeed(String speed) { this.speed = speed; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return name + " (" + speed + " - ₹" + price + ")";
    }
}
