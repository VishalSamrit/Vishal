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

public class ExamCardActivity2 extends AppCompatActivity {
    ImageView uploadImage3;
    Button saveButton3;
    EditText uploadTopic3, uploadDesc3, uploadLang3;
    String imageURL3;
    Uri uri3;
    Uri urlImage3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_card2);
        uploadImage3 = findViewById(R.id.uploadImage3);
        uploadDesc3 = findViewById(R.id.uploadDesc3);
        uploadTopic3 = findViewById(R.id.uploadTopic3);
        uploadLang3 = findViewById(R.id.uploadLang3);
        saveButton3 = findViewById(R.id.saveButton3);
        ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == Activity.RESULT_OK){
                            Intent data = result.getData();
                            uri3 = data.getData();
                            uploadImage3.setImageURI(uri3);
                        } else {
                            Toast.makeText(ExamCardActivity2.this, "No Image Selected", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
        uploadImage3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent photoPicker = new Intent(Intent.ACTION_PICK);
                photoPicker.setType("image/*");
                activityResultLauncher.launch(photoPicker);
            }
        });

        saveButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
            }
        });
    }
    public void saveData(){
        if (uri3==null){
            Toast.makeText(this, "ERROR", Toast.LENGTH_SHORT).show();
            return;
        }
        StorageReference storageReference = FirebaseStorage.getInstance().getReference().child("exam")
                .child(FirebaseAuth.getInstance().getUid());
        AlertDialog.Builder builder = new AlertDialog.Builder(ExamCardActivity2.this);
        builder.setCancelable(false);
        builder.setView(R.layout.activity_progress_layout);
        AlertDialog dialog = builder.create();
        dialog.show();
        storageReference.putFile(uri3).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                Task<Uri> uriTask = taskSnapshot.getStorage().getDownloadUrl();
                while (!uriTask.isComplete());
                urlImage3 = uriTask.getResult();
                imageURL3 = urlImage3.toString();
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
        String Name = uploadTopic3.getText().toString();
        String docName = uploadDesc3.getText().toString();
        String contact = uploadLang3.getText().toString();

        if (Name.isEmpty()) {
            uploadTopic3.setError("Name cannot be empty");
        }
        if (docName.isEmpty()) {
            uploadDesc3.setError("Document Name cannot be empty");
        }
        if (contact.isEmpty()) {
            uploadLang3.setError("Contact no. cannot be empty");
        }

        Map<String, Object> User = new HashMap<>();
        User.put("Name", Name);
        User.put("Document Name", docName);
        User.put("Contact", contact);


        FirebaseFirestore.getInstance().collection("exam").document(FirebaseAuth.getInstance().getUid()).set(User).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Toast.makeText(ExamCardActivity2.this, "Sucessfully Data Uploaded", Toast.LENGTH_SHORT).show();

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(ExamCardActivity2.this,e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}