package com.example.gramakhata;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;

public class GramaKhataRepository {
    private CustomerDao customerDao;
    private TransactionDao transactionDao;
    private LiveData<List<Customer>> allCustomers;

    public GramaKhataRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        customerDao = db.customerDao();
        transactionDao = db.transactionDao();
        allCustomers = customerDao.getAllCustomersSortedByBalance();
    }

    public LiveData<List<Customer>> getAllCustomers() {
        return allCustomers;
    }

    public void insertCustomer(Customer customer) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            customerDao.insert(customer);
        });
    }

    public void addTransactionAndUpdateBalance(Transaction transaction, double amountChange) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            // 1. Insert the transaction
            transactionDao.insert(transaction);
            
            // 2. Update the customer's cached balance for fast sorting/display
            // In a real app, we'd use a transaction or a more robust way, 
            // but for this project's scope, we'll update the customer entity.
            customerDao.updateBalance(transaction.getCustomerId(), amountChange);
        });
    }
    
    public LiveData<Double> getDailyCollection(long startOfDay) {
        return transactionDao.getDailyCollection(startOfDay);
    }
}