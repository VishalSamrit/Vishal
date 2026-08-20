package com.example.vishal1;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class HomeFragment extends Fragment {

    CardView admissionCard;
    CardView scholorshipCard;
    CardView examCard;
    CardView hostelCard;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        admissionCard = view.findViewById(R.id.admissionCard);
        scholorshipCard = view.findViewById(R.id.scholorshipCard);
        examCard = view.findViewById(R.id.examCard);
        hostelCard = view.findViewById(R.id.hostelCard);


        admissionCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), AdmissionCardActivity.class));
            }
        });
        scholorshipCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), ScholorshipCardActivity.class));
            }
        });
        examCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), ExamCardActivity2.class));
            }
        });
        hostelCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), HostelCardActivity.class));
            }
        });


        return view;
    }
}