package com.example.sjp5;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NavUtils;

import java.util.List;

public class AddStudentGroupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_students_group);
    }

    public void onGrpAddClick(View view) {
        var number = (EditText) findViewById(R.id.addGroupNumber);
        var faculty = (EditText) findViewById(R.id.addFaculty);
        StudentsGroup.addGroup(
                new StudentsGroup(number.getText().toString(),
                        faculty.getText().toString(),
                        0, false, false, List.of()
                )
        );
        NavUtils.navigateUpFromSameTask(this);
    }
}
