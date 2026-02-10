package com.example.listycitylab3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class CustomList extends ArrayAdapter<City> {

    public CustomList(Context context, ArrayList<City> cities) {
        super(context, 0, cities);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItemView = convertView;
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(R.layout.content, parent, false);
        }
        City currentCity = getItem(position);
        if (currentCity != null) {
            TextView cityTextView = listItemView.findViewById(R.id.city_text);
            TextView provinceTextView = listItemView.findViewById(R.id.province_text);

            cityTextView.setText(currentCity.getCityName());
            provinceTextView.setText(currentCity.getProvinceName());
        }

        return listItemView;
    }
}