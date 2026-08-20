package com.example.vishal1;

import static com.example.vishal1.R.*;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.vishal1.databinding.ActivityMainBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import static com.example.vishal1.R.id;
import static com.example.vishal1.R.layout;


public class MainActivity extends AppCompatActivity {

ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding= ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        replaceFragment(new HomeFragment());
        binding.bottomNavigation.setBackground(null);

        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            if (item.getItemId() == id.home) {
                replaceFragment(new HomeFragment());
            } else if (item.getItemId() == id.profile) {
                replaceFragment(new ProfileFragment());
            }else if (item.getItemId() == id.search) {
                Toast.makeText(MainActivity.this ,"Search Fragement", Toast.LENGTH_SHORT ).show();
            }else if (item.getItemId() == id.image) {
                replaceFragment(new recycler_item());
            }else if (item.getItemId() == id.shorts) {
               Toast.makeText(MainActivity.this ,"Shorts Fragement", Toast.LENGTH_SHORT ).show();
            }
            return true;
        });
        }


    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frame_layout, fragment);
        fragmentTransaction.commit();

    }
}
