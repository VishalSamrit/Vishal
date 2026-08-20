package com.example.vishal1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.auth.User;

public class ProfileFragment extends Fragment {

    private TextView profileName, profileLastName, profileUsername, profileAge;
    private TextView titleName, titleUsername;
    private Button editProfile, signOut;
    FirebaseAuth auth;

    private DatabaseReference usersRef;
    private FirebaseUser currentUser;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        auth = FirebaseAuth.getInstance();

        profileName = view.findViewById(R.id.profileName);
        profileLastName = view.findViewById(R.id.profileLastName);
        profileUsername = view.findViewById(R.id.profileUsername);
        profileAge = view.findViewById(R.id.profileContact);
        titleName = view.findViewById(R.id.titleName);
        titleUsername = view.findViewById(R.id.titleUsername);
        editProfile = view.findViewById(R.id.editButton);
        signOut = view.findViewById(R.id.logoutButton);

        currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            String userId = currentUser.getUid();

            FirebaseFirestore.getInstance().collection("User").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                @Override
                public void onSuccess(DocumentSnapshot documentSnapshot) {
                    profileName.setText(documentSnapshot.getString("First Name"));
                    titleName.setText(documentSnapshot.getString("First Name"));
                    profileLastName.setText(documentSnapshot.getString("Last Name"));
                    profileUsername.setText(documentSnapshot.getString("User Name"));
                    titleUsername.setText(documentSnapshot.getString("User Name"));
                    profileAge.setText(documentSnapshot.getString("Contact"));
                }
            });

        }
        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(getActivity(), LogInActivity.class));
                
            }
        });
        return view;
    }
}

