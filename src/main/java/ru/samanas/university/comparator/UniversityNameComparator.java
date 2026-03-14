package ru.samanas.university.comparator;

import org.apache.commons.lang3.StringUtils;
import ru.samanas.university.model.University;

import java.util.Comparator;

public class UniversityNameComparator implements Comparator<University> {

    @Override
    public int compare(University u1, University u2) {
        return StringUtils.compare(u1.getFullName(), u2.getFullName());
    }
}
