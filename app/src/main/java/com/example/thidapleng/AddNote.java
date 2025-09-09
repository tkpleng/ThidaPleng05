package com.example.thidapleng;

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

public class AddNote extends AppCompatActivity {

    private EditText etUserName, etPassword;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUserName = findViewById(R.id.editTextText);
        etPassword = findViewById(R.id.editTextText2);
        btnSave    = findViewById(R.id.button3);

        btnSave.setOnClickListener(v -> {
            String name = etUserName.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (name.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบ", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = null;
            if (name.equals("admin01") && pass.equals("1234")) {
                user = new User("admin01", "1234");
                user.setEmail("admin@gmail.com");
            } else if (name.equals("Thidaphan") && pass.equals("tkpleng05")) {
                user = new User("Thidaphan", "tkpleng05");
                user.setEmail("plengthidaphan05@gmail.com");
            }

            if (user == null) {
                Toast.makeText(this, "ไม่พบผู้ใช้หรือรหัสผ่านไม่ถูกต้อง", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent result = new Intent();
            result.putExtra("user", user);
            setResult(RESULT_OK, result);
            finish();
        });
    }
}