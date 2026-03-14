package ru.samanas.university.comparator;

import ru.samanas.university.model.Student;

import java.util.Comparator;

public class StudentAvgScoreComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Float.compare(s2.getAvgExamScore(), s1.getAvgExamScore());
    }
}