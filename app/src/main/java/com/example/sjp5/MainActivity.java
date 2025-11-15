package com.example.sjp5;

import android.os.Bundle;

import android.content.Intent;
import android.view.View;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onBtnShowGroupsClick(View view) {
        Intent intent = new Intent(this, GroupsListActivity.class);
        startActivity(intent);
    }
}
