package software.ulpgc.katas.architecture.model;

import java.util.Locale;

public enum Gender {
    Male, Female, Unknown;

    public static Gender of(String gender){
        return gender.equalsIgnoreCase("male") ? Male
                : gender.equalsIgnoreCase("female") ? Female : Unknown;

    }
}
