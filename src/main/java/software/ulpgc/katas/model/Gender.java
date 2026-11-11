package software.ulpgc.katas.model;

import java.util.Locale;

public enum Gender {
    Male, Female, Unknown;

    public static Gender of(String gender) {
        return gender.toLowerCase().equals("male") ? Male :
                gender.toLowerCase().equals("female") ? Female : Unknown;
    }
}
