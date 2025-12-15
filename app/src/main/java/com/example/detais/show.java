package com.example.detais;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class show extends AppCompatActivity {
private Intent get;

    private TextView  age,gender,name, adress;
    private ImageView iv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);
        get=getIntent();

        name=findViewById(R.id.name1);
        age=findViewById(R.id.age1);
        adress=findViewById(R.id.addres1);
        gender=findViewById(R.id.gender1);
        iv=findViewById(R.id.img);
        name.setText("name: " + get.getStringExtra("NAME"));
        age.setText("age:"+get.getStringExtra("AGE"));
        gender.setText("gender:"+get.getStringExtra("GENDER"));
        adress.setText("adress: " + get.getStringExtra("ADDRESS"));
        iv.setImageBitmap(MainActivity.img);


    }
}