package com.example.gramakhata;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private GramaKhataViewModel viewModel;
    private CustomerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.customerList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CustomerAdapter();
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(GramaKhataViewModel.class);

        // Observe the list of customers from Room DB
        viewModel.getAllCustomers().observe(this, customers -> {
            adapter.setCustomers(customers);
        });

        adapter.setOnCustomerClickListener(new CustomerAdapter.OnCustomerClickListener() {
            @Override
            public void onGiveClick(Customer customer) {
                showTransactionDialog(customer, true); // true for Give (Koduvudu)
            }

            @Override
            public void onTakeClick(Customer customer) {
                showTransactionDialog(customer, false); // false for Take (Tegedukolluvudu)
            }

            @Override
            public void onRemindClick(Customer customer) {
                sendWhatsAppReminder(customer);
            }
        });

        Button btnAdd = findViewById(R.id.btnAddCustomer);
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddCustomerActivity.class);
            startActivity(intent);
        });
    }

    private void showTransactionDialog(Customer customer, boolean isGive) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(isGive ? "Give (Koduvudu)" : "Take (Tegedukolluvudu)");
        
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        input.setHint("Enter Amount");
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String amountStr = input.getText().toString();
            if (!amountStr.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                double finalAmount = isGive ? amount : -amount;
                viewModel.addTransaction(customer.getId(), finalAmount, isGive ? "Credit" : "Payment");
                
                // Update local object for instant feedback
                customer.setBalance(customer.getBalance() + finalAmount);
                Toast.makeText(this, "Balance Updated", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void sendWhatsAppReminder(Customer customer) {
        if (customer.getBalance() <= 0) {
            Toast.makeText(this, "No due for " + customer.getName(), Toast.LENGTH_SHORT).show();
            return;
        }

        String phoneNumber = customer.getPhoneNumber();
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            Toast.makeText(this, "No phone number saved for " + customer.getName(), Toast.LENGTH_SHORT).show();
            return;
        }

        // Auto-format for India if 10 digits are entered
        if (phoneNumber.length() == 10) {
            phoneNumber = "91" + phoneNumber;
        }

        String message = "Namaskara " + customer.getName() + ", your due at Grama-Khata is ₹" + customer.getBalance() + ". Please clear it soon.";
        
        try {
            // Open WhatsApp directly with the stored number
            String url = "https://api.whatsapp.com/send?phone=" + phoneNumber + "&text=" + Uri.encode(message);
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
        }
    }
}