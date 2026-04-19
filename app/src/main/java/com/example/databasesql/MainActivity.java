package com.example.databasesql;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText name, email, phone;
    RadioGroup rg;
    Button add, view;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        rg = findViewById(R.id.radioGroup);

        add = findViewById(R.id.btnAdd);
        view = findViewById(R.id.btnView);

        add.setOnClickListener(v -> {

            String n = name.getText().toString();
            String e = email.getText().toString();
            String p = phone.getText().toString();

            int id = rg.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);
            String role = rb.getText().toString();


            if(n.isEmpty() || e.isEmpty() || p.isEmpty()){
                Toast.makeText(this,"Remplir tous les champs",Toast.LENGTH_SHORT).show();
                return;
            }

            if(!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()){
                Toast.makeText(this,"Email invalide",Toast.LENGTH_SHORT).show();
                return;
            }

            if(!p.matches("[0-9]{8,}")){
                Toast.makeText(this,"Téléphone invalide",Toast.LENGTH_SHORT).show();
                return;
            }
            if(n.isEmpty() || e.isEmpty() || p.isEmpty()){
                Toast.makeText(this,"Remplir tous les champs",Toast.LENGTH_SHORT).show();
                return;
            }


            if(!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()){
                Toast.makeText(this,"Email invalide",Toast.LENGTH_SHORT).show();
                return;
            }


            if(!p.matches("[0-9]{8,}")){
                Toast.makeText(this,"Téléphone invalide",Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = db.insert(n,e,p,role);

            Toast.makeText(this,
                    inserted ? "Ajout réussi" : "Beurre",
                    Toast.LENGTH_SHORT).show();
        });

        view.setOnClickListener(v -> {
            startActivity(new Intent(this, ViewActivity.class));
        });
    }
}