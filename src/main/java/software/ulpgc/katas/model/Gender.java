package software.ulpgc.katas.model;

import java.util.Locale;

public enum Gender {
    Male("Male"), Female("Female"), Unknown("Unkown");

    private final String value;
    Gender(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Gender of(String gender) {
        return gender.toLowerCase().equals("male") ? Male :
                gender.toLowerCase().equals("female") ? Female : Unknown;
    }
}
