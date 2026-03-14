package ru.samanas.university.main;

import ru.samanas.university.model.Student;
import ru.samanas.university.model.StudyProfile;
import ru.samanas.university.model.University;

import ru.samanas.university.enums.StudentComparatorType;
import ru.samanas.university.enums.UniversityComparatorType;
import ru.samanas.university.utils.ComparatorUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        List<University> universities = new ArrayList<>();



        University university = new University()
                .setId("1")
                .setFullName("Московский Государственный Университет")
                .setShortName("МГУ")
                .setYearOfFoundation(1918)
                .setMainProfile(StudyProfile.COMPUTER_SCIENCE);



        Student student = new Student()
                .setFullName("Дмитрий Петрович")
                .setUniversityId("1")
                .setCurrentCourseNumber(2)
                .setAvgExamScore(4.5f);

        students.add(new Student()
                .setFullName("Кирилл Киров")
                .setUniversityId("2")
                .setCurrentCourseNumber(3)
                .setAvgExamScore(3.7f));

        students.add(new Student()
                .setFullName("Леон Лермонтов")
                .setUniversityId("4")
                .setCurrentCourseNumber(2)
                .setAvgExamScore(5.7f));



        universities.add(university);
        students.add(student);



        Comparator<Student> studentComparator =
                ComparatorUtils.getStudentComparator(StudentComparatorType.AVG_SCORE);

        Comparator<University> universityComparator =
                ComparatorUtils.getUniversityComparator(UniversityComparatorType.FULL_NAME);



        System.out.println("Студенты:");

        students.stream()
                .sorted(studentComparator)
                .forEach(System.out::println);


        System.out.println("\nУниверситеты:");

        universities.stream()
                .sorted(universityComparator)
                .forEach(System.out::println);
    }
}