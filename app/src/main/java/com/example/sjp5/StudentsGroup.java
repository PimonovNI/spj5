package com.example.sjp5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StudentsGroup {
    private String number;
    private String facultyName;
    private int educationLevel;
    private boolean contractExistsFlg;
    private boolean privilageExistsFlg;
    private List<Student> students;

    public StudentsGroup(String number, String facultyName, int educationLevel, boolean contractExistsFlg, boolean privilageExistsFlg, List<Student> students) {
        this.number = number;
        this.facultyName = facultyName;
        this.educationLevel = educationLevel;
        this.contractExistsFlg = contractExistsFlg;
        this.privilageExistsFlg = privilageExistsFlg;
        this.students = students;
    }

    public String getNumber() {
        return number;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public List<Student> getStudents() {
        return students;
    }

    public int getEducationLevel() {
        return educationLevel;
    }

    public boolean isContractExistsFlg() {
        return contractExistsFlg;
    }

    public boolean isPrivilageExistsFlg() {
        return privilageExistsFlg;
    }

    private static final ArrayList<StudentsGroup> groups = new ArrayList<>(
            Arrays.asList(
                    new StudentsGroup(
                            "301", "Комп'ютерних наук", 0, true, false,
                            List.of(
                                    new Student("Микита", "Петренко"),
                                    new Student("Олег", "Іванов")
                            )
                    ),
                    new StudentsGroup(
                            "302", "Комп'ютерних наук", 0, true, false,
                            List.of(
                                    new Student("Андрій", "Сидоренко")
                            )
                    ),
                    new StudentsGroup(
                            "308", "Комп'ютерних наук", 0, true, true,
                            List.of()
                    ),
                    new StudentsGroup(
                            "309", "Комп'ютерних наук", 0, true, false,
                            List.of()
                    ),
                    new StudentsGroup(
                            "501", "Комп'ютерних наук", 1, false, true,
                            List.of(
                                    new Student("Марія", "Коваль")
                            )
                    )
            )
    );

    @Override
    public String toString() {
        return number;
    }

    public static StudentsGroup getGroup(String groupNumber) {
        for (var s : groups) {
            if (s.getNumber().equals(groupNumber)) {
                return s;
            }
        }
        return null;
    }

    public static List<String> names() {
        return groups.stream()
                .map(StudentsGroup::getFacultyName)
                .collect(Collectors.toList());
    }

    public static List<StudentsGroup> groups() {
        return new ArrayList<>(groups);
    }

    public static void addGroup(StudentsGroup group) {
        groups.add(group);
    }
}
