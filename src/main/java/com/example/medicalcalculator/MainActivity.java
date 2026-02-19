package com.example.medicalcalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    double conversionRate = 2.2, weightEntered, convertedWeight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        getSupportActionBar().setLogo(R.mipmap.ic_launcher);
        getSupportActionBar().setDisplayUseLogoEnabled(true);

        final EditText weight = findViewById(R.id.txtWeight);
        final RadioButton lbToKilo = findViewById(R.id.radLbTOKilo);  // fixed ID
        final RadioButton kiloToLb = findViewById(R.id.radKiloToLB);  // fixed ID
        final TextView result = findViewById(R.id.txtResult);
        Button convert = findViewById(R.id.btnConvert);

        convert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (weight.getText().length() > 0) {
                    weightEntered = Double.parseDouble(weight.getText().toString());
                    DecimalFormat tenth = new DecimalFormat("#.#");

                    if (lbToKilo.isChecked()) {
                        if (weightEntered <= 500) {
                            convertedWeight = weightEntered / conversionRate;
                            result.setText(tenth.format(convertedWeight) + " kilograms");
                        } else {
                            Toast.makeText(MainActivity.this, "Pounds must be less than 500", Toast.LENGTH_LONG).show();
                        }
                    } else if (kiloToLb.isChecked()) {
                        if (weightEntered <= 225) {
                            convertedWeight = weightEntered * conversionRate;
                            result.setText(tenth.format(convertedWeight) + " pounds");
                        } else {
                            Toast.makeText(MainActivity.this, "Kilos must be less than 225", Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(MainActivity.this, "Please select a conversion option", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Please enter a weight", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
