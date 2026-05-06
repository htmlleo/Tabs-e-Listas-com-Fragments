package com.example.androidapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;

public class CalculatorFragment extends Fragment {

    private EditText grade1EditText, grade2EditText, grade3EditText;
    private Button calculateButton, resetButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calculator, container, false);

        grade1EditText = view.findViewById(R.id.edit_text_grade1);
        grade2EditText = view.findViewById(R.id.edit_text_grade2);
        grade3EditText = view.findViewById(R.id.edit_text_grade3);
        calculateButton = view.findViewById(R.id.button_calculate);
        resetButton = view.findViewById(R.id.button_reset);

        calculateButton.setOnClickListener(v -> calculateAverage());
        resetButton.setOnClickListener(v -> resetFields());

        return view;
    }

    private void calculateAverage() {
        String grade1Str = grade1EditText.getText().toString();
        String grade2Str = grade2EditText.getText().toString();
        String grade3Str = grade3EditText.getText().toString();

        if (grade1Str.isEmpty() || grade2Str.isEmpty() || grade3Str.isEmpty()) {
            Snackbar.make(getView(), "Por favor, preencha todas as notas.", Snackbar.LENGTH_SHORT).show();
            return;
        }

        try {
            double grade1 = Double.parseDouble(grade1Str);
            double grade2 = Double.parseDouble(grade2Str);
            double grade3 = Double.parseDouble(grade3Str);

            double average = (grade1 + grade2 + grade3) / 3;
            String result;

            if (average < 4) {
                result = "Reprovado direto";
            } else if (average >= 4 && average < 6) {
                result = "Em recuperação";
            } else {
                result = "Aprovado";
            }

            Snackbar.make(getView(), "Média: " + String.format("%.2f", average) + " - " + result, Snackbar.LENGTH_LONG).show();

        } catch (NumberFormatException e) {
            Snackbar.make(getView(), "Por favor, insira notas válidas.", Snackbar.LENGTH_SHORT).show();
        }
    }

    private void resetFields() {
        grade1EditText.setText("");
        grade2EditText.setText("");
        grade3EditText.setText("");
        Snackbar.make(getView(), "Campos resetados!", Snackbar.LENGTH_SHORT).show();
    }
}
