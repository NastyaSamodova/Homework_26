package ru.samanas.university.comparator;
import ru.samanas.university.model.University;
import java.util.Comparator;

public class UniversityYearComparator implements Comparator<University> {

        @Override
        public int compare(University u1, University u2) {
            return Integer.compare(u1.getYearOfFoundation(), u2.getYearOfFoundation());
        }
    }

