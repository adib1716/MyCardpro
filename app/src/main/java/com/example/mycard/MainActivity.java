package com.example.mycard;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ScrollView mainScrollView;
    TextView txtTitle, txtBgLabel;
    ImageView imgPerson;
    EditText edtName, edtYear;
    ImageButton btnPrevious, btnNext;
    Button btnCreate;
    RadioGroup radioColors;
    RadioButton radioWhite, radioYellow, radioBlack;
    Switch switchDark;

    int currentImage = 0;

    int[] images = {
            R.drawable.i1,
            R.drawable.i2,
            R.drawable.i3,
            R.drawable.i4
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int pad = (int) (20 * getResources().getDisplayMetrics().density);
            v.setPadding(pad + systemBars.left, pad + systemBars.top,
                    pad + systemBars.right, pad + systemBars.bottom);
            return insets;
        });

        mainScrollView = findViewById(R.id.mainScrollView);
        txtTitle = findViewById(R.id.txtTitle);
        txtBgLabel = findViewById(R.id.txtBgLabel);
        imgPerson = findViewById(R.id.imgPerson);
        edtName = findViewById(R.id.edtName);
        edtYear = findViewById(R.id.edtYear);

        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);
        btnCreate = findViewById(R.id.btnCreate);

        radioColors = findViewById(R.id.radioColors);
        radioWhite = findViewById(R.id.radioWhite);
        radioYellow = findViewById(R.id.radioYellow);
        radioBlack = findViewById(R.id.radioBlack);
        switchDark = findViewById(R.id.switchDark);

        applyDarkMode(switchDark.isChecked());
        switchDark.setOnCheckedChangeListener((buttonView, isChecked) -> applyDarkMode(isChecked));

        btnNext.setOnClickListener(view -> {
            if (++currentImage >= images.length) {
                currentImage = 0;
            }
            imgPerson.setImageResource(images[currentImage]);
        });

        btnPrevious.setOnClickListener(view -> {
            if (--currentImage < 0) {
                currentImage = images.length - 1;
            }
            imgPerson.setImageResource(images[currentImage]);
        });

        btnCreate.setOnClickListener(view -> {
            String name = edtName.getText().toString().trim();
            String year = edtYear.getText().toString().trim();

            if (name.isEmpty()) {
                edtName.setError("Please enter your name");
                edtName.requestFocus();
                return;
            }

            if (year.isEmpty()) {
                edtYear.setError("Please enter your birth year");
                edtYear.requestFocus();
                return;
            }

            String color = "white";
            int checkedColorId = radioColors.getCheckedRadioButtonId();
            if (checkedColorId == R.id.radioYellow) {
                color = "yellow";
            } else if (checkedColorId == R.id.radioBlack) {
                color = "black";
            } else if (checkedColorId == -1) {
                Toast.makeText(this, "Please select a background color", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, PreviewActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("year", year);
            intent.putExtra("color", color);
            intent.putExtra("image", images[currentImage]);
            startActivity(intent);
        });
    }

    private void applyDarkMode(boolean isDarkMode) {
        int bgColor = isDarkMode ? Color.BLACK : Color.WHITE;
        int textColor = isDarkMode ? Color.WHITE : Color.BLACK;
        int hintColor = isDarkMode ? Color.LTGRAY : Color.GRAY;
        ColorStateList tint = ColorStateList.valueOf(textColor);

        mainScrollView.setBackgroundColor(bgColor);
        txtTitle.setTextColor(textColor);
        txtBgLabel.setTextColor(textColor);
        edtName.setTextColor(textColor);
        edtName.setHintTextColor(hintColor);
        edtName.setBackgroundTintList(tint);
        edtYear.setTextColor(textColor);
        edtYear.setHintTextColor(hintColor);
        edtYear.setBackgroundTintList(tint);
        radioWhite.setTextColor(textColor);
        radioWhite.setButtonTintList(tint);
        radioYellow.setTextColor(textColor);
        radioYellow.setButtonTintList(tint);
        radioBlack.setTextColor(textColor);
        radioBlack.setButtonTintList(tint);
        switchDark.setTextColor(textColor);
    }
}