package ru.samanas.university.model;

public enum StudyProfile {

    MEDICINE("Медицина"),
    ENGINEERING("Инженерия"),
    ECONOMICS("Экономика"),
    LAW("Юриспруденция"),
    COMPUTER_SCIENCE("Компьютерные науки");

    private final String profileName;

    StudyProfile(String profileName) {
        this.profileName = profileName;
    }

    public String getProfileName() {
        return profileName;
    }
}