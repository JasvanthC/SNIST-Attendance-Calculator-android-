package com.example.snistattendance;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etAttended, etTotal;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        etAttended = findViewById(R.id.etAttended);
        etTotal = findViewById(R.id.etTotal);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v ->{

        String attendedText=etAttended.getText().toString();
        String totaltext = etTotal.getText().toString();

        if(attendedText.isEmpty()||totaltext.isEmpty()){
            tvResult.setText("Please enter all values");
        return;}

        int attended = Integer.parseInt(attendedText);
        int total = Integer.parseInt(totaltext);

        if(attended>total){
            tvResult.setText("Attended classes cannot exceed total classes");
            return;
        }

        if(attended<=0 || total<=0){
            tvResult.setText(("Attended or Total value cannot be zero or negative!!"));
            return;
        }


        double attendance = ((double)attended/total)*100;

        tvResult.setText(String.format("Attendance: %.2f%%", attendance));
        });

    }
}
