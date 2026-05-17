package com.example.gramakhata;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "customers")
public class Customer {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String phoneNumber;
    private String photoUri; // To avoid confusion between similar names
    private double balance; // Current net balance (Kodu/Tegedu)

    public Customer(String name, String phoneNumber, String photoUri, double balance) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.photoUri = photoUri;
        this.balance = balance;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPhotoUri() { return photoUri; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}