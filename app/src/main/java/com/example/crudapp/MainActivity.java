package com.example.crudapp;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName, etEmail;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    TextView tvResult;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link XML views
        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);

        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        tvResult = findViewById(R.id.tvResult);

        // Database object
        db = new DatabaseHelper(this);

        // INSERT
        btnInsert.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();

            boolean result = db.insertData(name, email);

            if (result) {
                Toast.makeText(MainActivity.this,
                        "Data Inserted",
                        Toast.LENGTH_SHORT).show();

                etName.setText("");
                etEmail.setText("");
            } else {
                Toast.makeText(MainActivity.this,
                        "Insert Failed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // VIEW
        btnView.setOnClickListener(v -> {

            Cursor cursor = db.getData();

            if (cursor.getCount() == 0) {
                tvResult.setText("No Data Found");
                return;
            }

            StringBuilder builder = new StringBuilder();

            while (cursor.moveToNext()) {

                builder.append("ID : ")
                        .append(cursor.getString(0))
                        .append("\n");

                builder.append("Name : ")
                        .append(cursor.getString(1))
                        .append("\n");

                builder.append("Email : ")
                        .append(cursor.getString(2))
                        .append("\n\n");
            }

            tvResult.setText(builder.toString());
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {

            String id = etId.getText().toString();
            String name = etName.getText().toString();
            String email = etEmail.getText().toString();

            boolean result = db.updateData(id, name, email);

            if (result) {
                Toast.makeText(MainActivity.this,
                        "Data Updated",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this,
                        "Update Failed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {

            String id = etId.getText().toString();

            boolean result = db.deleteData(id);

            if (result) {
                Toast.makeText(MainActivity.this,
                        "Data Deleted",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this,
                        "Delete Failed",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}