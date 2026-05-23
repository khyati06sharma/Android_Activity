package com.example.activity;

import android.app.DatePickerDialog;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView tv1,tv2,tv3,tv4;
    EditText nameET,mobileEt,addressEt;
    Button btn;
    CheckBox c1;
    CheckBox c2;
    CheckBox c3;
    CheckBox c4;
    RadioGroup rg;
    RadioButton rb;
    ImageButton cal;
    DatePicker dpd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            tv1=findViewById(R.id.opDOB);
            tv2=findViewById(R.id.opName);
            tv3=findViewById(R.id.opGender);
            tv4=findViewById(R.id.opHobbies);
            nameET=findViewById(R.id.name);
            addressEt=findViewById(R.id.address);
            mobileEt=findViewById(R.id.mobile);
            btn=findViewById(R.id.submit);
            rg=findViewById(R.id.radio);
            c1=findViewById(R.id.dance);
            c2=findViewById(R.id.sing);
            c3=findViewById(R.id.travel);
            c4=findViewById(R.id.read);
            cal=findViewById(R.id.calendar);
            Calendar calendar = Calendar.getInstance();
            int yr = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH)+1;
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            cal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    DatePickerDialog dpd = new DatePickerDialog(MainActivity.this, new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                            tv2.setText("\nDOB : " + dayOfMonth + "/" + month + "/" + year);
                        }
                    },yr,month,day);
                   dpd.show();
                }
            });

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String name,add,mobile;
                    name = nameET.getText().toString();
                    mobile = mobileEt.getText().toString();
                    add = addressEt.getText().toString();
                    tv1.setText( "\nName : "+name+" \n\nMobile No. "+mobile + "\n\nAddress : " + add);

                    int gender = rg.getCheckedRadioButtonId();
                    rb = findViewById(gender);

                    tv3.setText("\nGender : " + rb.getText().toString());

                    String hobbies = "";
                    if (c1.isChecked())
                        hobbies += c1.getText().toString() + " ";
                    if (c2.isChecked())
                        hobbies += c2.getText().toString() + " ";
                    if (c3.isChecked())
                        hobbies += c3.getText().toString() + " ";
                    if (c4.isChecked())
                        hobbies += c4.getText().toString() + " ";

                    tv4.setText("\nHobbies : " + hobbies);

                }
            });

            return insets;
        });
    }
}