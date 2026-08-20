package com.example.vishal1;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;

public class DownloadCard3 extends AppCompatActivity {
    ImageView image;

    TextView name,contact,docName;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_download_card3);
        name = findViewById(R.id.detailName3);
        contact = findViewById(R.id.detailContact3);
        docName = findViewById(R.id.detailTitle3);
        image = findViewById(R.id.detailImage3);
        FirebaseStorage.getInstance().getReference().child("exam").child(FirebaseAuth.getInstance().getUid()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(DownloadCard3.this).load(uri).into(image);
                FirebaseFirestore.getInstance().collection("exam").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        name.setText(documentSnapshot.getString("Name"));
                        contact.setText(documentSnapshot.getString("Contact"));
                        docName.setText(documentSnapshot.getString("Document Name"));

                    }
                });

            }
        });
    }
}