package com.example.mycard;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PreviewActivity extends AppCompatActivity {

    ImageView previewImage;
    TextView txtName, txtYear;
    ToggleButton btnStatus;
    Button btnEdit;
    LinearLayout previewLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview_activitiy);

        previewImage = findViewById(R.id.previewImage);
        txtName = findViewById(R.id.txtName);
        txtYear = findViewById(R.id.txtYear);
        btnStatus = findViewById(R.id.btnStatus);
        btnEdit = findViewById(R.id.btnEdit);
        previewLayout = findViewById(R.id.previewLayout);

        ViewCompat.setOnApplyWindowInsetsListener(previewLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int pad = (int) (25 * getResources().getDisplayMetrics().density);
            v.setPadding(pad + systemBars.left, pad + systemBars.top,
                    pad + systemBars.right, pad + systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String year = intent.getStringExtra("year");
        String color = intent.getStringExtra("color");
        if (color == null) {
            color = "white";
        }
        int image = intent.getIntExtra("image", R.drawable.i1);

        txtName.setText("Name: " + (name != null ? name : ""));
        txtYear.setText("Birth Year: " + (year != null ? year : ""));
        previewImage.setImageResource(image);

        if (color.equals("yellow")) {
            previewLayout.setBackgroundColor(getColor(R.color.card_yellow));
        } else if (color.equals("black")) {
            previewLayout.setBackgroundColor(Color.BLACK);
        } else {
            previewLayout.setBackgroundColor(Color.WHITE);
        }

        int textColor = color.equals("black") ? Color.WHITE : Color.BLACK;
        txtName.setTextColor(textColor);
        txtYear.setTextColor(textColor);

        updateConnectionStatus(btnStatus.isChecked());
        btnStatus.setOnCheckedChangeListener((buttonView, isChecked) ->
                updateConnectionStatus(isChecked));

        btnEdit.setOnClickListener(v -> finish());
    }

    private void updateConnectionStatus(boolean isConnected) {
        if (isConnected) {
            btnStatus.setBackgroundColor(Color.parseColor("#4CAF50"));
        } else {
            btnStatus.setBackgroundColor(Color.parseColor("#F44336"));
        }
    }
}