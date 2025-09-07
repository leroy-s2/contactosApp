package com.silvacorporation_apps.contactosapp.presentation.view;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.silvacorporation_apps.contactosapp.R;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView ivProfile = findViewById(R.id.ivProfile);
        TextView tvName = findViewById(R.id.tvName);
        TextView tvPhone = findViewById(R.id.tvPhone);
        TextView tvEmail = findViewById(R.id.tvEmail);

        // Recibir datos
        String name = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");

        // Evitar crash si son null
        if (name != null) tvName.setText(name);
        if (phone != null) tvPhone.setText(phone);
        if (email != null) tvEmail.setText(email);

        // Imagen placeholder
        ivProfile.setImageResource(R.drawable.ic_user_placeholder);
    }
}
