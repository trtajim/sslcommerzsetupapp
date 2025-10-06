package com.tajim.sslcommerzsetup;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tajim.sslcommerzsetup.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());

        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.btnPay.setOnClickListener(v->{
            String name , address, email, number,  amount ;
            name = binding.edName.getText().toString();
            address = binding.edAddress.getText().toString();
            email = binding.edEmail.getText().toString();
            number = binding.edNumber.getText().toString();
            amount = binding.edAmount.getText().toString();
            String postData = "";

            postData = "total_amount="+amount+"&cus_name="+name+"&cus_add="+address+"&cus_email="+email+"&cus_phone="+number;
            Intent intent = new Intent(MainActivity.this, PaymentActivity.class);
            intent.putExtra("postData", postData);
            startActivity(intent);



        });
    }
}