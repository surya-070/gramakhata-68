package com.example.gramakhata;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface TransactionDao {
    @Insert
    void insert(Transaction transaction);

    @Query("SELECT * FROM transactions WHERE customerId = :customerId ORDER BY timestamp DESC")
    LiveData<List<Transaction>> getTransactionsForCustomer(int customerId);

    @Query("SELECT SUM(amount) FROM transactions WHERE timestamp >= :startOfDay")
    LiveData<Double> getDailyCollection(long startOfDay);
}