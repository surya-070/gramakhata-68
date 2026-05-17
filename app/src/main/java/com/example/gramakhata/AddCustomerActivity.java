package com.example.gramakhata;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.textfield.TextInputEditText;

public class AddCustomerActivity extends AppCompatActivity {

    private GramaKhataViewModel viewModel;
    private TextInputEditText etCustomerName;
    private TextInputEditText etPhoneNumber;
    private TextInputEditText etBalance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_customer);

        viewModel = new ViewModelProvider(this).get(GramaKhataViewModel.class);

        etCustomerName = findViewById(R.id.etCustomerName);
        etPhoneNumber = findViewById(R.id.etPhoneNumber);
        etBalance = findViewById(R.id.etBalance);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String name = etCustomerName.getText().toString().trim();
            String phone = etPhoneNumber.getText().toString().trim();
            String balanceStr = etBalance.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.isEmpty()) {
                Toast.makeText(this, "Please enter a phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            double initialBalance = 0;
            if (!balanceStr.isEmpty()) {
                try {
                    initialBalance = Double.parseDouble(balanceStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Invalid balance", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            // Save to Room DB via ViewModel
            Customer newCustomer = new Customer(name, phone, null, initialBalance);
            viewModel.insertCustomer(newCustomer);

            Toast.makeText(this, "Customer Profile Created", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}