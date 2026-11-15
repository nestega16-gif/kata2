package software.ulpgc.katas.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenderTest {

    @Test
    void of_parses_male_ignoring_case() {
        assertEquals(Gender.Male, Gender.of("Male"));
        assertEquals(Gender.Male, Gender.of("MALE"));
        assertEquals(Gender.Male, Gender.of("male"));
    }

    @Test
    void of_parses_female_ignoring_case() {
        assertEquals(Gender.Female, Gender.of("Female"));
        assertEquals(Gender.Female, Gender.of("FEMALE"));
    }

    @Test
    void of_returns_unknown_for_other_values() {
        assertEquals(Gender.Unknown, Gender.of("other"));
        assertEquals(Gender.Unknown, Gender.of(""));
    }

    @Test
    void getValue_returns_text_representation() {
        assertEquals("male", Gender.Male.getValue());
        assertEquals("female", Gender.Female.getValue());
        assertEquals("unknown", Gender.Unknown.getValue());
    }
}
