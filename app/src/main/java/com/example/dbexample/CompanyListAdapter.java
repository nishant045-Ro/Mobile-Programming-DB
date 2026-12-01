package com.example.dbexample;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CompanyListAdapter extends ArrayAdapter<String> {

    Activity context;
    List<String> id, name, address;

    public CompanyListAdapter(@NonNull Activity context, List<String> id, List<String> name, List<String> address) {
        super(context, R.layout.item_company,id);
        this.id = id;
        this.name = name;
        this.address = address;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.item_company,null,true);

        TextView tvName = rowView.findViewById(R.id.tvName);
        TextView tvAddress = rowView.findViewById(R.id.tvAddress);

        tvName.setText(name.get(position));
        tvAddress.setText(address.get(position));


        return rowView;
    }
}
