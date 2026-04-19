package com.example.databasesql;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ViewActivity extends AppCompatActivity {
    EditText search;

    ListView listView;
    DatabaseHelper db;
    ArrayList<String> list;
    ArrayList<String> ids;
    ArrayAdapter<String> adapter;
    Button back;
    Button sort;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view);
        listView = findViewById(R.id.listView);
        search = findViewById(R.id.search);
        sort = findViewById(R.id.btnSort);

        back = findViewById(R.id.btnBack);

        db = new DatabaseHelper(this);

        list = new ArrayList<>();
        ids = new ArrayList<>();

        loadData();
        sort.setOnClickListener(v -> {

            list.clear();
            ids.clear();

            Cursor res = db.getWritableDatabase()
                    .rawQuery("SELECT * FROM employee ORDER BY NAME ASC", null);

            while(res.moveToNext()){
                ids.add(res.getString(0));
                list.add(
                        "ID: "+res.getString(0) +
                                "\nNom: "+res.getString(1) +
                                "\nEmail: "+res.getString(2) +
                                "\nTel: "+res.getString(3) +
                                "\nRole: "+res.getString(4)
                );
            }

            adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, list);

            listView.setAdapter(adapter);
        });
        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                list.clear();
                ids.clear();

                Cursor res = db.getWritableDatabase()
                        .rawQuery("SELECT * FROM employee WHERE NAME LIKE '%"+s+"%'", null);

                while(res.moveToNext()){
                    ids.add(res.getString(0));
                    list.add(res.getString(1) + " | " + res.getString(2));
                }

                adapter.notifyDataSetChanged();
            }

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(android.text.Editable s) {}
        });


        back.setOnClickListener(v -> finish());


        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selectedId = ids.get(position);

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Choisir action");

            builder.setItems(new CharSequence[]{"Modifier", "Supprimer"}, (dialog, which) -> {

                if(which == 0){
                    // Modifier (simple version)
                    db.update(selectedId,"NomModifié","email@mail.com","00000000","Manager");
                    Toast.makeText(this,"Modifié",Toast.LENGTH_SHORT).show();
                    loadData();

                } else {

                    db.delete(selectedId);
                    Toast.makeText(this,"Supprimé",Toast.LENGTH_SHORT).show();
                    loadData();
                }
            });

            builder.show();
        });
    }


    private void loadData(){
        list.clear();
        ids.clear();

        Cursor res = db.getAll();

        if(res.getCount() == 0){
            Toast.makeText(this,"Aucune donnée",Toast.LENGTH_SHORT).show();
            return;
        }

        while(res.moveToNext()){
            ids.add(res.getString(0));
            list.add(
                    "ID: "+res.getString(0) +
                            "\nNom: "+res.getString(1) +
                            "\nEmail: "+res.getString(2) +
                            "\nTel: "+res.getString(3) +
                            "\nRole: "+res.getString(4)
            );
        }

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, list);

        listView.setAdapter(adapter);
    }

}
