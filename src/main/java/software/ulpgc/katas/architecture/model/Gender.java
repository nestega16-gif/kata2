package software.ulpgc.katas.architecture.model;

public enum Gender {
    Male("male"), Female("female"), Unknown("");

    private final String name;
    Gender(String name) {
        this.name = name;
    }

    public static Gender of(String name) {
        return name.toLowerCase().equals("male") ? Male :
                name.toLowerCase().equals("female") ? Female : Unknown;
    }

    public String getName(){
        return this.name;
    }
}
