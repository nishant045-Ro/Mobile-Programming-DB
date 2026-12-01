package com.example.dbexample;

import android.database.Cursor;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class CompanyListActivity extends AppCompatActivity {

    ListView lvCompanyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_company_list);

        lvCompanyList = findViewById(R.id.lvCompanyList);
        registerForContextMenu(lvCompanyList);

        InternDBHelper dbHelper = new InternDBHelper(this);

        Cursor cursor = dbHelper.ReadData();

        List<String> idList = new ArrayList<>();
        List<String> nameList = new ArrayList<>();
        List<String> addressList = new ArrayList<>();



        while (cursor.moveToNext()){
            idList.add(cursor.getInt(0)+"");
            nameList.add(cursor.getString(1)+"");
            addressList.add(cursor.getString(2)+"");
        }

        CompanyListAdapter listAdapter = new CompanyListAdapter(this,idList,nameList,addressList);
        lvCompanyList.setAdapter(listAdapter);





    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View V , ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu,V, menuInfo);
        menu.add(0, 1, 0, "Delete");

    }
}