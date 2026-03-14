package ru.samanas.university.utils;

import ru.samanas.university.comparator.*;
import ru.samanas.university.enums.*;

import java.util.Comparator;

public final class ComparatorUtils {

    private ComparatorUtils() {}

    public static Comparator getStudentComparator(StudentComparatorType type) {

        return switch (type) {

            case FULL_NAME -> new StudentNameComparator();
            case AVG_SCORE -> new StudentAvgScoreComparator();
        };
    }

    public static Comparator getUniversityComparator(UniversityComparatorType type) {

        return switch (type) {

            case FULL_NAME -> new UniversityNameComparator();
            case YEAR -> new UniversityYearComparator();
        };
    }
}