package com.example.detais;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private int age = 14;
    private EditText name, adress;
    private RadioButton m, f;
    private Button take, next3;

    private Boolean isMale = true;
    private String gender;

    public static Bitmap img; // الصورة المشتركة مع show.java

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Spinner ageSpinner = findViewById(R.id.spinner);
        name = findViewById(R.id.name);
        adress = findViewById(R.id.address);
        take = findViewById(R.id.Picture);
        next3 = findViewById(R.id.next);
        m = findViewById(R.id.male);
        f = findViewById(R.id.female);
        RadioGroup genderGroup = findViewById(R.id.groub);

        // التعامل مع اختيار الجنس
        genderGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.male) {
                    isMale = true;
                    gender = "Male";
                } else if (checkedId == R.id.female) {
                    isMale = false;
                    gender = "Female";
                }
            }
        });

        // إعداد Spinner للأعمار
        List<Integer> ages = Arrays.asList(14, 15, 16, 17);
        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                ages
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ageSpinner.setAdapter(adapter);

        ageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                age = ages.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // التقاط صورة بالكاميرا
        take.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent2 = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent2, 0);
            }
        });

        // زر الانتقال إلى Show Activity
        next3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // قراءة النصوص بعد أن يكتبها المستخدم
                String nameInput = name.getText().toString();
                String addressInput = adress.getText().toString();

                // إنشاء Intent
                Intent intent = new Intent(MainActivity.this, show.class);
                intent.putExtra("NAME", nameInput);
                intent.putExtra("ADDRESS", addressInput);
                intent.putExtra("AGE", ageSpinner.getSelectedItem().toString());
                intent.putExtra("GENDER", gender);

                startActivity(intent);
            }
        });
    }

    // استقبال الصورة من الكاميرا
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 0 && resultCode == RESULT_OK && data != null){
            img = (Bitmap) data.getExtras().get("data");
        }
    }
}