package com.example.gramakhata;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transactions")
public class Transaction {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int customerId;
    private double amount; // Positive for 'Give' (Koduvudu), Negative for 'Take' (Tegedukolluvudu)
    private long timestamp;
    private String note;

    public Transaction(int customerId, double amount, long timestamp, String note) {
        this.customerId = customerId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.note = note;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCustomerId() { return customerId; }
    public double getAmount() { return amount; }
    public long getTimestamp() { return timestamp; }
    public String getNote() { return note; }
}