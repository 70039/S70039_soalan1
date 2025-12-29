package com.example.s70039_soalan1;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    private EditText edtAmount;
    private RadioGroup rgTip;
    private RadioButton rb5, rb10, rb15;
    private Button btnCalculate;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtAmount = findViewById(R.id.edtAmount);
        rgTip = findViewById(R.id.rgTip);
        rb5 = findViewById(R.id.rb5);
        rb10 = findViewById(R.id.rb10);
        rb15 = findViewById(R.id.rb15);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSubmit();
            }

            private void handleSubmit() {
                String amount = edtAmount.getText().toString().trim();


                if (amount.isEmpty()) {
                    edtAmount.setError("Amount required");
                    edtAmount.requestFocus();
                    return;
                }

                if (amount == 0) {
                    edtAmount.setError("Amount must be greater than 0");
                    edtAmount.requestFocus();
                    return;
                }

                double edtAmount = double.parseDouble(amount);

                int selectedId = rgTip.getCheckedRadioButtonId();
                if (selectedId == -1){
                    Toast.makeText(this,"Please select tip percentage", Toast.LENGTH_SHORT.show());
                    return;
                }

                    double tipPercent = 0;
                    if (selectedId == R.id.rb5) {
                        tipPercent = 5%;
                    }else if (selectedId == R.id.rb10) {
                        tipPercent = 10%;
                    }else if (selectedId == R.id.rb15) {
                        tipPercent = 15%;
                }
                double tipResult = amount * (tipPercent/100.0);
                String message = String.format("Tip amount: RM%.2f", tipResult);
                Toast.makeText(this, message, Toast.LENGTH_LONG.show());
            }
        });

    }
}
