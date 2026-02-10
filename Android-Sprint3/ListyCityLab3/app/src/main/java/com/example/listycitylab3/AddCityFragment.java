package com.example.listycitylab3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {

    private EditText inputCity;
    private EditText inputProvince;
    private OnFragmentInteractionListener listener;
    private City targetCity; 

    public interface OnFragmentInteractionListener {
        void onOkPressed(City city);
        void onEditPressed(City city, String newName, String newProvince);
    }

    public AddCityFragment() {
        super();
    }

    public AddCityFragment(City city) {
        this.targetCity = city;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            listener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.fragment_add_city, null);

        inputCity = view.findViewById(R.id.city_name_edit_text);
        inputProvince = view.findViewById(R.id.province_edit_text);

        boolean isEditMode = (targetCity != null);
        if (isEditMode) {
            inputCity.setText(targetCity.getCityName());
            inputProvince.setText(targetCity.getProvinceName());
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        
        return builder
            .setView(view)
            .setTitle(isEditMode ? "Edit City" : "Add City")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("OK", (dialog, which) -> {
                String cityText = inputCity.getText().toString();
                String provinceText = inputProvince.getText().toString();

                if (isValid(cityText, provinceText)) {
                    if (isEditMode) {
                        listener.onEditPressed(targetCity, cityText, provinceText);
                    } else {
                        listener.onOkPressed(new City(cityText, provinceText));
                    }
                }
            })
            .create();
    }
    private boolean isValid(String city, String province) {
        return !city.trim().isEmpty() && !province.trim().isEmpty();
    }
}