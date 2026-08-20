package com.example.vishal1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Admin_home extends AppCompatActivity {
    CardView admissionCard1;
    CardView scholorshipCard1;
    CardView examCard1;
    CardView hostelCard1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);
        admissionCard1 =findViewById(R.id.admissionCard1);
        scholorshipCard1 =findViewById(R.id.scholorshipCard1);
        examCard1 =findViewById(R.id.examCard1);
        hostelCard1 =findViewById(R.id.hostelCard1);
        admissionCard1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Admin_home.this, admin_admission.class));
            }
        });
        scholorshipCard1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Admin_home.this, ScholorshipCardActivity.class));
            }
        });
        examCard1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Admin_home.this, ExamCardActivity2.class));
            }
        });
        hostelCard1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Admin_home.this, HostelCardActivity.class));
            }
        });

    }
}