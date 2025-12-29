package com.example.s72585_soalan1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    // 1) Declare view references
    private EditText edtBill;
    private RadioGroup rgTip;
    private RadioButton rb5, rb10, rb15;
    private Button btnCalc;
    private TextView txtResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // IMPORTANT
// 2) Initialize references using findViewById
        edtBill = findViewById(R.id.edtName);
        rgTip = findViewById(R.id.rgTip);
        rb5 = findViewById(R.id.rb5);
        rb10 = findViewById(R.id.rb10);
        rb15 = findViewById(R.id.rb15);
        btnCalc = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);
// 3) Spinner adapter (from strings.xml)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.tips, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        rgTip.setOnCapturedPointerListener((View.OnCapturedPointerListener) adapter);
// 4) Button click listener
        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleSubmit();
            }
        });
        rgTip.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
// Change image for fun (if drawable resources available)
                if (checkedId == R.id.rb5) {
// imgLogo.setImageResource(R.drawable.ic_male);
                } else if (checkedId == R.id.rb10) {
// imgLogo.setImageResource(R.drawable.ic_female);
                }
            }
        });
    }
    private void handleSubmit() {
// Read EditText
        String name = edtBill.getText().toString().trim();
// Validate
        if (name.isEmpty()) {
            edtBill.setError("Bill required");
            edtBill.requestFocus();
            return;
        }
// Read
        String tip = "";
        int selectedId = rgTip.getCheckedRadioButtonId();
        if (selectedId == R.id.rb5) tip = "5%";
        else if (selectedId == R.id.rb10) tip = "10%";
        else tip = "Unspecified";
// Read CheckBox/Switch/Spinner// Compose summary
        String summary = "Bill: " + edtBill +
                "\nTip: " + tip ;
// Update UI & show toast
        txtResult.setText(summary);
        Toast.makeText(this, "Tips Calculated!", Toast.LENGTH_SHORT).show();
    }
}