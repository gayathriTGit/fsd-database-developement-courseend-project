package com.example.model;

public class Batch {

    int id;
    String name;
    String time;
    String description;

    public Batch(int id, String name, String description, String time ) {
        this.id = id;
        this.name = name;
        this.time = time;
        this.description = description;
    }

    public Batch(String name,  String description, String time) {
        this.name = name;
        this.time = time;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String desc) {
        this.description = desc;
    }
}
