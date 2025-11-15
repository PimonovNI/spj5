package com.example.sjp5;

import androidx.annotation.NonNull;

public class Student {
    private String firstName;
    private String secondName;

    public Student(String firstName, String secondName) {
        this.firstName = firstName;
        this.secondName = secondName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    @NonNull
    @Override
    public String toString() {
        return firstName + " " + secondName;
    }
}
