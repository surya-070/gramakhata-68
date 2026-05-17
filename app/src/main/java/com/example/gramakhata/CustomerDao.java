package com.example.gramakhata;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface CustomerDao {
    @Insert
    void insert(Customer customer);

    @Update
    void update(Customer customer);

    @Query("SELECT * FROM customers ORDER BY balance DESC")
    LiveData<List<Customer>> getAllCustomersSortedByBalance();

    @Query("UPDATE customers SET balance = balance + :amountChange WHERE id = :customerId")
    void updateBalance(int customerId, double amountChange);

    @Query("SELECT * FROM customers WHERE id = :id")
    LiveData<Customer> getCustomerById(int id);
}