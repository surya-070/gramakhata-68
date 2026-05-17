package com.example.gramakhata;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.Calendar;
import java.util.List;

public class GramaKhataViewModel extends AndroidViewModel {
    private GramaKhataRepository repository;
    private LiveData<List<Customer>> allCustomers;

    public GramaKhataViewModel(Application application) {
        super(application);
        repository = new GramaKhataRepository(application);
        allCustomers = repository.getAllCustomers();
    }

    public LiveData<List<Customer>> getAllCustomers() {
        return allCustomers;
    }

    public void insertCustomer(Customer customer) {
        repository.insertCustomer(customer);
    }

    public void addTransaction(int customerId, double amount, String note) {
        Transaction transaction = new Transaction(customerId, amount, System.currentTimeMillis(), note);
        // Use the repository method that updates both the transaction log and the customer balance
        repository.addTransactionAndUpdateBalance(transaction, amount);
    }

    public LiveData<Double> getDailyCollection() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return repository.getDailyCollection(calendar.getTimeInMillis());
    }
}