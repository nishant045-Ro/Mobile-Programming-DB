package com.example.dbexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtAddress,edtId;
    Button btnAdd, btnGetData;

    InternDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        dbHelper = new InternDBHelper(this);

        edtName = findViewById(R.id.edtName);
        edtId = findViewById(R.id.edtID);
        edtAddress = findViewById(R.id.edtAddress);

        btnAdd = findViewById(R.id.btnAdd);
        btnGetData = findViewById(R.id.btnGetData);

        // Add Company ClickListener
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String id = edtId.getText().toString();
                String name = edtName.getText().toString();
                String address = edtAddress.getText().toString();

                dbHelper.insertData(Integer.parseInt(id), name, address);

                Toast.makeText(MainActivity.this,
                        "Data Inserted Successfully",
                        Toast.LENGTH_SHORT).show();

                edtId.setText("");
                edtName.setText("");
                edtAddress.setText("");

            }
        });

        // Get Data ClickListener
        btnGetData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, CompanyListActivity.class);
                startActivity(intent);
            }
        });
    }
}