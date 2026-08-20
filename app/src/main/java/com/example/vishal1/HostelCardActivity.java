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

public class HostelCardActivity extends AppCompatActivity {
    ImageView uploadImage1;
    Button saveButton1;
    EditText uploadTopic1, uploadDesc1, uploadLang1;
    String imageURL1;
    Uri uri1;
    Uri urlImage1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hostel_card);
        uploadImage1 = findViewById(R.id.uploadImage1);
        uploadDesc1 = findViewById(R.id.uploadDesc1);
        uploadTopic1 = findViewById(R.id.uploadTopic1);
        uploadLang1 = findViewById(R.id.uploadLang1);
        saveButton1 = findViewById(R.id.saveButton1);
        ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == Activity.RESULT_OK){
                            Intent data = result.getData();
                            uri1 = data.getData();
                            uploadImage1.setImageURI(uri1);
                        } else {
                            Toast.makeText(HostelCardActivity.this, "No Image Selected", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
        uploadImage1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent photoPicker = new Intent(Intent.ACTION_PICK);
                photoPicker.setType("image/*");
                activityResultLauncher.launch(photoPicker);
            }
        });

        saveButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
            }
        });
    }
    public void saveData(){
        if (uri1==null){
            Toast.makeText(this, "ERROR", Toast.LENGTH_SHORT).show();
            return;
        }
        StorageReference storageReference = FirebaseStorage.getInstance().getReference().child("hostel")
                .child(FirebaseAuth.getInstance().getUid());
        AlertDialog.Builder builder = new AlertDialog.Builder(HostelCardActivity.this);
        builder.setCancelable(false);
        builder.setView(R.layout.activity_progress_layout);
        AlertDialog dialog = builder.create();
        dialog.show();
        storageReference.putFile(uri1).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                Task<Uri> uriTask = taskSnapshot.getStorage().getDownloadUrl();
                while (!uriTask.isComplete());
                urlImage1 = uriTask.getResult();
                imageURL1 = urlImage1.toString();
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
        String Name = uploadTopic1.getText().toString();
        String docName = uploadDesc1.getText().toString();
        String contact = uploadLang1.getText().toString();

        if (Name.isEmpty()) {
            uploadTopic1.setError("Name cannot be empty");
        }
        if (docName.isEmpty()) {
            uploadDesc1.setError("Document Name cannot be empty");
        }
        if (contact.isEmpty()) {
            uploadLang1.setError("Contact no. cannot be empty");
        }

        Map<String, Object> User = new HashMap<>();
        User.put("Name", Name);
        User.put("Document Name", docName);
        User.put("Contact", contact);


        FirebaseFirestore.getInstance().collection("hostel").document(FirebaseAuth.getInstance().getUid()).set(User).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(HostelCardActivity.this, "Sucessfully Data Uploaded", Toast.LENGTH_SHORT).show();

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(HostelCardActivity.this,e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}