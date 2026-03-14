package ru.samanas.university.comparator;

import ru.samanas.university.model.Student;
import org.apache.commons.lang3.StringUtils;

import java.util.Comparator;

public class StudentNameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return StringUtils.compare(s1.getFullName(), s2.getFullName());
    }
}