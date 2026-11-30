package com.campus.registry;

public class Item {
    private final int id;
    private final String name, category, description, date, location, type, status;

    public Item(int id, String name, String category, String description,
                String date, String location, String type, String status) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.date = date;
        this.location = location;
        this.type = type;
        this.status = status;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public String getLocation() { return location; }
    public String getType() { return type; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("#%-4d %-5s %-18s | %-14s | %-12s | %s",
                id, type, name, category, date, location);
    }
}
