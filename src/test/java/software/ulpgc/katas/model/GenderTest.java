package software.ulpgc.katas.model;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.model.Gender;

import static org.junit.jupiter.api.Assertions.*;

class GenderTest {

    @Test
    void has_male_female_and_unknown_values() {
        assertArrayEquals(new Gender[]{Gender.Male, Gender.Female, Gender.Unknown}, Gender.values());
    }

    @Test
    void valueOf_parses_exact_names() {
        assertEquals(Gender.Male, Gender.valueOf("Male"));
        assertEquals(Gender.Female, Gender.valueOf("Female"));
        assertEquals(Gender.Unknown, Gender.valueOf("Unknown"));
    }

    @Test
    void valueOf_throws_for_unknown_names() {
        assertThrows(IllegalArgumentException.class, () -> Gender.valueOf("other"));
    }
}
