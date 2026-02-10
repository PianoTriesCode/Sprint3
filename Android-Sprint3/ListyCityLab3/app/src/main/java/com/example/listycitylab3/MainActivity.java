package com.example.listycitylab3;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AddCityFragment.OnFragmentInteractionListener {

    // UI Components
    private ListView cityListView;
    private FloatingActionButton addCityButton;

    // Data & Adapter
    private ArrayAdapter<City> cityAdapter;
    private ArrayList<City> cityDataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initViews();
        initData();
        setupCityList();
        setupListeners();
    }

    private void initViews() {
        cityListView = findViewById(R.id.city_list);
        addCityButton = findViewById(R.id.add_city_button);
    }

    private void initData() {
        cityDataList = new ArrayList<>();
        cityDataList.add(new City("Edmonton", "AB"));
        cityDataList.add(new City("Vancouver", "BC"));
        cityDataList.add(new City("Toronto", "ON"));
    }

    private void setupCityList() {
        cityAdapter = new CustomList(this, cityDataList);
        cityListView.setAdapter(cityAdapter);
    }

    private void setupListeners() {
        addCityButton.setOnClickListener(v -> {
            new AddCityFragment().show(getSupportFragmentManager(), "ADD_CITY");
        });

        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            City selectedCity = cityDataList.get(position);
            new AddCityFragment(selectedCity).show(getSupportFragmentManager(), "EDIT_CITY");
        });
    }

    @Override
    public void onOkPressed(City newCity) {
        cityAdapter.add(newCity);
        cityAdapter.notifyDataSetChanged();
    }

    @Override
    public void onEditPressed(City cityToEdit, String newName, String newProvince) {
        cityToEdit.setCityName(newName);
        cityToEdit.setProvinceName(newProvince);
        cityAdapter.notifyDataSetChanged();
    }
}