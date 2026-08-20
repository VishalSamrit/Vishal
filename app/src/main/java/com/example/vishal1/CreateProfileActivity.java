package com.example.vishal1;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.annotations.NotNull;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CreateProfileActivity extends AppCompatActivity {

    EditText userfirstName, userlastName, contact,username;
    Button createUserButton;
    FirebaseFirestore db;
    ImageView uploadProfile;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_profile);
        FirebaseApp.initializeApp(this);
        userfirstName = findViewById(R.id.first_name);
        userlastName = findViewById(R.id.last_name);
        contact = findViewById(R.id.contactno);
        username = findViewById(R.id.user_name);
        createUserButton = findViewById(R.id.create_user_btn);

        createUserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String FirstName = userfirstName.getText().toString();
                String LastName = userlastName.getText().toString();
                String Contact = contact.getText().toString();
                String Username = username.getText().toString();
                db = FirebaseFirestore.getInstance();

                if (FirstName.isEmpty()) {
                    userfirstName.setError("First Name cannot be empty");
                }
                if (LastName.isEmpty()) {
                    userlastName.setError("Last Name cannot be empty");
                }
                if (Username.isEmpty()) {
                    username.setError("User Name cannot be empty");
                }
                if (Contact.isEmpty()) {
                    contact.setError("Contact cannot be empty");
                }

                Map<String, Object> User = new HashMap<>();
                User.put("First Name", FirstName);
                User.put("Last Name", LastName);
                User.put("User Name", Username);
                User.put("Contact", Contact);

                db.collection("User").document(FirebaseAuth.getInstance().getUid()).set(User).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(CreateProfileActivity.this, "Sucessfully Created user", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(CreateProfileActivity.this, LogInActivity.class));
                        finish();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(CreateProfileActivity.this, "Failed to create user", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}





