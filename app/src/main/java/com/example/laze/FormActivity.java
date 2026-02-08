package com.example.laze;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class FormActivity extends AppCompatActivity {
    public static final String val_1 = "VALUE_1";
    public static final String val_2 = "VALUE_2";
    private EditText edtValue1, edtValue2;
    private Button btnConfim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        edtValue1 = findViewById(R.id.edtValue1);
        edtValue2 = findViewById(R.id.edtValue2);
        btnConfim = findViewById(R.id.btnConfirm);

        btnConfim.setOnClickListener(v -> {
            String value1 = edtValue1.getText().toString().trim();
            String value2 = edtValue2.getText().toString().trim();
            if (val_1.isEmpty() || val_2.isEmpty()){
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin",Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(FormActivity.this, ScanActivity.class);
            intent.putExtra(val_1, value1);
            intent.putExtra(val_2, value2);
            strartActivity(intent);
        });
    }
}