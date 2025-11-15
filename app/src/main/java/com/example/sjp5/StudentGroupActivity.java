package com.example.sjp5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StudentGroupActivity extends AppCompatActivity {

    public static final String GROUP_NUMBER = "groupnumber";

    private String num;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_students_group);

        var intent = getIntent();
        num = intent.getStringExtra(GROUP_NUMBER);
        var group = StudentsGroup.getGroup(num);

        if (group == null) {
            return;
        }

        var txtNum = (EditText) findViewById(R.id.grpNumberEdit);
        txtNum.setText(group.getNumber());

        var txtFac = (EditText) findViewById(R.id.facultyEdit);
        txtFac.setText(group.getFacultyName());

        var imgGroup = (TextView) findViewById(R.id.grpNumberImageTxt);
        imgGroup.setText(group.getNumber());

        var imgFac = (TextView) findViewById(R.id.grpNumberImageTxt);
        imgFac.setText(group.getFacultyName());
    }

    public void onOkBntClick(View view) {
        String outString = "Група " + ((TextView) findViewById(R.id.grpNumberEdit)).getText() + "\n";

        outString += "Факультет " + ((TextView) findViewById(R.id.facultyEdit)).getText() + "\n";

        if (((RadioButton) findViewById(R.id.edu_level_master)).isChecked()) {
            outString += "рівень освіти магістр\n";
        } else {
            outString += "рівень освіти бакалавр\n";
        }

        if (((CheckBox) findViewById(R.id.contract_flg)).isChecked()) {
            outString += "контрактники є\n";
        } else {
            outString += "контрактників немає\n";
        }

        if (((CheckBox) findViewById(R.id.privilege_flg)).isChecked()) {
            outString += "є пільговики\n";
        } else {
            outString += "пільговиків немає\n";
        }

        Toast.makeText(this, outString, Toast.LENGTH_LONG).show();
    }

    public void onStudentListClick(View view) {
        Intent intent = new Intent(this, StudentsListActivity.class);
        intent.putExtra(StudentGroupActivity.GROUP_NUMBER, num);
        startActivity(intent);
    }
}
