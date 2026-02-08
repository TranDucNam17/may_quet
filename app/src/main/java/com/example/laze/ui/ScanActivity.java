package com.example.laze.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.laze.FormActivity;
import com.example.laze.R;
import com.example.laze.adapter.ScannedItemAdapter;
import com.example.laze.model.ScannedItem;

import java.util.ArrayList;

public class ScanActivity extends AppCompatActivity {
    private TextView tvScanStatus, tvValue1, tvValue2;
    private EditText edtFiled3, edtField4;
    private RecyclerView rvList;
    private Button btnAction_1, btnAction_2, btnAction_3, btnAction_4;
    private final ArrayList<ScannedItem> items = new ArrayList<>();
    private ScannedItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);

        tvScanStatus = findViewById(R.id.tvScanStatus);
        tvValue1 = findViewById(R.id.tvValue1);
        tvValue2 = findViewById(R.id.tvValue2);
        edtFiled3 = findViewById(R.id.edtField3);
        edtField4 = findViewById(R.id.edtField4);
        rvList = findViewById(R.id.rvList);

        btnAction_1 = findViewById(R.id.btnAction1);
        btnAction_2 = findViewById(R.id.btnAction2);
        btnAction_3 = findViewById(R.id.btnAction3);
        btnAction_4 = findViewById(R.id.btnAction4);

        // Nhận 2 giá trị từ FormaActivity
        String v1 = getIntent().getStringExtra(FormActivity.val_1);
        String v2 = getIntent().getStringExtra(FormActivity.val_2);
        tvValue1.setText(v1 != null ? v1 : "--");
        tvValue2.setText(v2 != null ? v2 : "--");

        adapter  new ScannedItemAdapter(items, position -> {
            items.remove(position);
            adapter.notifyItemRemoved(position);
            setStatusNeutra("Xóa thành công");
        });
        rvList.setLayoutManager(new LinearLayoutManager(this));
        rvList.setAdapter(adapter);

        btnAction_1.setText("Quét");
        btnAction_2.setText("Thêm");
        btnAction_3.setText("Xóa hết");
        btnAction_4.setText("Hoàn tất");

        btnAction_1.setOnClickListener(v -> {
            // TODO: quét barcode
            String fake = "CODE_" + System.currentTimeMillis();
            edtFiled3.setText(fake);
            setStatusSuccess("Quét thành công " + fake);
        });

        btnAction_2.setOnClickListener(v -> {
            String f3 = edtFiled3.getText().toString().trim();
            String f4 = edtField4.getText().toString().trim();
            if (f3.isEmpty() || f4.isEmpty()){
                setStatusError("Vui lòng nhập đầy đủ thông tin");
                return;
            }
            items.add(new ScannedItem(f3, f4));
            adapter.notifyItemRemoved(items.size() - 1);

            edtFiled3.setText("");
            edtField4.setText("");
            setStatusSuccess("Đã thêm vào danh sách");
        });

        btnAction_3.setOnClickListener(v -> {
            items.clear();
            adapter.notifyDataSetChanged();
            setStatusNeutral("Đã xóa toàn bộ danh sách");
        });

        btnAction_4.setOnClickListener(v -> {
            // TODO: xử lý hoàn tất (lưu DB / gửi API / export...)
            finish();
        });

        setStatusNeutral("Sẵn sàng quét");

        private void setStatusSuccess(String msg) {
            tvScanStatus.setText(msg);
            tvScanStatus.setBackgroundResource(R.drawable.bg_status_success);
        }

        private void setStatusError(String msg) {
            tvScanStatus.setText(msg);
            tvScanStatus.setBackgroundResource(R.drawable.bg_status_error);
        }

        private void setStatusNeutral(String msg) {
            tvScanStatus.setText(msg);
            tvScanStatus.setBackgroundResource(R.drawable.bg_status_neutral);
        }
    }
}