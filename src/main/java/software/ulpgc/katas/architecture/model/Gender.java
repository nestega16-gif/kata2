package software.ulpgc.katas.architecture.model;

import java.util.Locale;

public enum Gender {
    Male("male"), Female("female"), Unknown("unknown");

    private final String value;
    Gender(String value) {
        this.value = value;
    }

    public static Gender of(String gender){
        return gender.equalsIgnoreCase("male") ? Male
                : gender.equalsIgnoreCase("female") ? Female : Unknown;

    }

    public String getValue() {
        return value;
    }
}
