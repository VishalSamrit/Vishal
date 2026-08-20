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

public class DownloadCard1 extends AppCompatActivity {
    ImageView image;

    TextView name,contact,docName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_download_card1);
        name=findViewById(R.id.detailName1);
        contact=findViewById(R.id.detailContact1);
        docName=findViewById(R.id.detailTitle1);
        image=findViewById(R.id.detailImage1);
        FirebaseStorage.getInstance().getReference().child("hostel").child(FirebaseAuth.getInstance().getUid()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(DownloadCard1.this).load(uri).into(image);
                FirebaseFirestore.getInstance().collection("hostel").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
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