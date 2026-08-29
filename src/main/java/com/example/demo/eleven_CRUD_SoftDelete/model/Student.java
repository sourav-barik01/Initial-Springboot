package com.example.demo.eleven_CRUD_SoftDelete.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id                                                     // Making the Id as Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // With This Id will be auto-incremented
    private Long Id;
    private String name;
    private int roll;
    private String email;
    private boolean isDeleted = false;


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getRoll() {
        return roll;
    }
    public void setRoll(int roll) {
        this.roll = roll;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }
}
