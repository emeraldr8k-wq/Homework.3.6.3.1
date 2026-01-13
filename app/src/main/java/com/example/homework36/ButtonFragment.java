package com.example.homework36;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;


public class ButtonFragment extends Fragment {

    public ButtonFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_button, container, false);
        Button button = (Button) view.findViewById(R.id.button);
        button.setOnClickListener(v ->{
            Toast.makeText(getContext(), "Талафеда", Toast.LENGTH_SHORT).show();
        });
        Button button2 = (Button) view.findViewById(R.id.button2);
        button2.setOnClickListener(v ->{
            Toast.makeText(getContext(), "Fbererbt", Toast.LENGTH_SHORT).show();
        });



        return view;

    }
}