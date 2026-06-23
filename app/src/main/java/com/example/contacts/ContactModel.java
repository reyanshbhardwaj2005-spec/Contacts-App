package com.example.contacts;
public class ContactModel {
    int id;
    String name;
    String number;
    int image;
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getNumber() {
        return number;
    }
    public int getImage() {
        return image;
    }
    public ContactModel(int id, String name, String number, int image) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.image = image;
    }
    public ContactModel(String name, String number) {
        this.name = name;
        this.number = number;
    }
}