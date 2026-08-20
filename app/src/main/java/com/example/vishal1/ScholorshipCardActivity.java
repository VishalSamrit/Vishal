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
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.HashMap;
import java.util.Map;

public class ScholorshipCardActivity extends AppCompatActivity {
    ImageView uploadImage2;
    Button saveButton2;
    EditText uploadTopic2, uploadDesc2, uploadLang2;
    String imageURL2;
    Uri uri2;
    Uri urlImage2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scholorship_card);

        uploadImage2 = findViewById(R.id.uploadImage2);
        uploadDesc2 = findViewById(R.id.uploadDesc2);
        uploadTopic2 = findViewById(R.id.uploadTopic2);
        uploadLang2 = findViewById(R.id.uploadLang2);
        saveButton2 = findViewById(R.id.saveButton2);
        ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == Activity.RESULT_OK){
                            Intent data = result.getData();
                            uri2 = data.getData();
                            uploadImage2.setImageURI(uri2);
                        } else {
                            Toast.makeText(ScholorshipCardActivity.this, "No Image Selected", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
        uploadImage2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent photoPicker = new Intent(Intent.ACTION_PICK);
                photoPicker.setType("image/*");
                activityResultLauncher.launch(photoPicker);
            }
        });

        saveButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
            }
        });
    }
    public void saveData(){
        if (uri2==null){
            Toast.makeText(this, "ERROR", Toast.LENGTH_SHORT).show();
            return;
        }
        StorageReference storageReference = FirebaseStorage.getInstance().getReference().child("scholorship")
                .child(FirebaseAuth.getInstance().getUid());
        AlertDialog.Builder builder = new AlertDialog.Builder(ScholorshipCardActivity.this);
        builder.setCancelable(false);
        builder.setView(R.layout.activity_progress_layout);
        AlertDialog dialog = builder.create();
        dialog.show();
        storageReference.putFile(uri2).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                Task<Uri> uriTask = taskSnapshot.getStorage().getDownloadUrl();
                while (!uriTask.isComplete());
                urlImage2 = uriTask.getResult();
                imageURL2 = urlImage2.toString();
                uploadData();
                dialog.dismiss();
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                dialog.dismiss();
            }
        });
    }
    public void uploadData(){
        String Name = uploadTopic2.getText().toString();
        String docName = uploadDesc2.getText().toString();
        String contact = uploadLang2.getText().toString();

        if (Name.isEmpty()) {
            uploadTopic2.setError("Name cannot be empty");
        }
        if (docName.isEmpty()) {
            uploadDesc2.setError("Document Name cannot be empty");
        }
        if (contact.isEmpty()) {
            uploadLang2.setError("Contact no. cannot be empty");
        }

        Map<String, Object> User = new HashMap<>();
        User.put("Name", Name);
        User.put("Document Name", docName);
        User.put("Contact", contact);


        FirebaseFirestore.getInstance().collection("scholorship").document(FirebaseAuth.getInstance().getUid()).set(User).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(ScholorshipCardActivity.this, "Sucessfully Data Uploaded", Toast.LENGTH_SHORT).show();

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(ScholorshipCardActivity.this,e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}