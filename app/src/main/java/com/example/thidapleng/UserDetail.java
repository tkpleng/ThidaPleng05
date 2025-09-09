package com.example.thidapleng;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserDetail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView tvName  = findViewById(R.id.textView);
        TextView tvEmail = findViewById(R.id.textView2);
        TextView tvPwd   = findViewById(R.id.textView3);

        User u = (User) getIntent().getSerializableExtra("user");
        if (u != null) {
            tvName.setText("Name: " + (u.getUsername() == null ? "-" : u.getUsername()));
            tvEmail.setText("Email: " + (u.getEmail() == null ? "-" : u.getEmail()));

            String pwd = u.getPassword();
            tvPwd.setText("Password: " + (pwd == null || pwd.isEmpty() ? "-" : "••••"));
        }
    }
}