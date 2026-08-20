package com.example.vishal1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;

public class admin_admission extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_admission);
        LinearLayout layout=findViewById(R.id.linearaddmision);
        FirebaseFirestore.getInstance().collection("addmision").get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
           if (queryDocumentSnapshots.isEmpty())
           {
               return;
           }
           for (DocumentSnapshot documentSnapshot:queryDocumentSnapshots){
               View view=getLayoutInflater().inflate(R.layout.activity_adminaddmisionview,null);
               TextView name=view.findViewById(R.id.nameadminaddmidsion);
               TextView con=view.findViewById(R.id.mobileadminaddmidsion);
                LinearLayout layout1=view.findViewById(R.id.clicklinearaddmision);
                name.setText("NAME:"+documentSnapshot.getString("Name"));
                con.setText("CONTACT: "+documentSnapshot.getString("Contact"));
                layout1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        FirebaseStorage.getInstance().getReference().child("addmission").child(documentSnapshot.getId()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                            @Override
                            public void onSuccess(Uri uri) {
                                Intent intent=new Intent(Intent.ACTION_VIEW);
                                intent.setData(uri);
                                startActivity(intent);
                            }
                        });
                    }
                });
                layout.addView(view);

           }
            }
        });
    }
}