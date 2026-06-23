package com.example.contacts;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    FloatingActionButton add;
    RecyclerView recyclerView;
    RecyclerAdapter adapter;
    MyDBHelper dbHelper;
    ArrayList<ContactModel> arrContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        add = findViewById(R.id.add);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new MyDBHelper(this);

        // Load contacts from SQLite
        arrContact = dbHelper.fetchUser();

        adapter = new RecyclerAdapter(arrContact, this);

        recyclerView.setAdapter(adapter);

        add.setOnClickListener(v -> {

            Dialog dialog = new Dialog(MainActivity.this);

            dialog.setContentView(R.layout.update_layout);

            EditText edtName = dialog.findViewById(R.id.edtContact);

            EditText edtNumber = dialog.findViewById(R.id.edtNumber);

            Button btnAdd = dialog.findViewById(R.id.btnUpdate);

            btnAdd.setText("Add Contact");

            btnAdd.setOnClickListener(view -> {

                String name = edtName.getText().toString().trim();

                String number = edtNumber.getText().toString().trim();

                if(name.isEmpty() || number.isEmpty()){
                    return;
                }

                // Save to SQLite
                dbHelper.insertUser(
                        name,
                        number,
                        R.drawable.ic_launcher_background
                );

                // Refresh RecyclerView
                arrContact.clear();
                arrContact.addAll(dbHelper.fetchUser());

                adapter.notifyDataSetChanged();

                recyclerView.scrollToPosition(
                        arrContact.size() - 1
                );

                dialog.dismiss();
            });

            dialog.show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        arrContact.clear();
        arrContact.addAll(dbHelper.fetchUser());

        adapter.notifyDataSetChanged();
    }
}