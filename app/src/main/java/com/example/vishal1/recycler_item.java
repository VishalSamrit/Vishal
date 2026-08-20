package com.example.vishal1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;


public class recycler_item extends Fragment {

    CardView cardimg,cardimg1,cardimg2,cardimg3,cardimg4;
    TextView title,prority,desc;
    TextView title1,prority1,desc1;
    TextView title2,prority2,desc2;
    TextView title3,prority3,desc3;
    ShapeableImageView image,image1,image2,image3,image4;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View  view = inflater.inflate(R.layout.fragment_recycler_item, container, false);

        cardimg = view.findViewById(R.id.recCard);
        title=view.findViewById(R.id.recTitle);
        prority=view.findViewById(R.id.recPriority);
        desc=view.findViewById(R.id.recDesc);
        image=view.findViewById(R.id.recImage);
        FirebaseStorage.getInstance().getReference().child("addmission").child(FirebaseAuth.getInstance().getUid()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getActivity()).load(uri).into(image);
                FirebaseFirestore.getInstance().collection("addmision").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        title.setText(documentSnapshot.getString("Name"));
                        prority.setText(documentSnapshot.getString("Contact"));
                        desc.setText(documentSnapshot.getString("Document Name"));

                    }
                });

            }
        });
        cardimg1 = view.findViewById(R.id.recCard1);
        title1=view.findViewById(R.id.recTitle1);
        prority1=view.findViewById(R.id.recPriority1);
        desc1=view.findViewById(R.id.recDesc1);
        image1=view.findViewById(R.id.recImage1);
        FirebaseStorage.getInstance().getReference().child("hostel").child(FirebaseAuth.getInstance().getUid()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getActivity()).load(uri).into(image1);
                FirebaseFirestore.getInstance().collection("hostel").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        title1.setText(documentSnapshot.getString("Name"));
                        prority1.setText(documentSnapshot.getString("Contact"));
                        desc1.setText(documentSnapshot.getString("Document Name"));

                    }
                });

            }
        });
        cardimg3 = view.findViewById(R.id.recCard3);
        title3=view.findViewById(R.id.recTitle3);
        prority3=view.findViewById(R.id.recPriority3);
        desc3=view.findViewById(R.id.recDesc3);
        image3=view.findViewById(R.id.recImage3);
        FirebaseStorage.getInstance().getReference().child("exam").child(FirebaseAuth.getInstance().getUid()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getActivity()).load(uri).into(image3);
                FirebaseFirestore.getInstance().collection("exam").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        title3.setText(documentSnapshot.getString("Name"));
                        prority3.setText(documentSnapshot.getString("Contact"));
                        desc3.setText(documentSnapshot.getString("Document Name"));

                    }
                });

            }
        });
        cardimg2 = view.findViewById(R.id.recCard2);
        title2=view.findViewById(R.id.recTitle2);
        prority2=view.findViewById(R.id.recPriority2);
        desc2=view.findViewById(R.id.recDesc2);
        image2=view.findViewById(R.id.recImage2);
        FirebaseStorage.getInstance().getReference().child("scholorship").child(FirebaseAuth.getInstance().getUid()).getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getActivity()).load(uri).into(image2);
                FirebaseFirestore.getInstance().collection("scholorship").document(FirebaseAuth.getInstance().getUid()).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        title2.setText(documentSnapshot.getString("Name"));
                        prority2.setText(documentSnapshot.getString("Contact"));
                        desc2.setText(documentSnapshot.getString("Document Name"));

                    }
                });

            }
        });

        cardimg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), DownloadCard.class));
            }
        });
        cardimg1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), DownloadCard1.class));
            }
        });
        cardimg2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), DownloadCard2.class));
            }
        });
        cardimg3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), DownloadCard3.class));
            }
        });
        return view;
    }
}