package software.ulpgc.katas.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import software.ulpgc.katas.architecture.model.Gender;

import static org.junit.jupiter.api.Assertions.*;

class GenderOfTest {

    // ---------- Casos base ----------
    @Test
    void of_male_returns_Male() {
        assertEquals(Gender.Male, Gender.of("male"));
    }

    @Test
    void of_female_returns_Female() {
        assertEquals(Gender.Female, Gender.of("female"));
    }

    @Test
    void getName_returns_lowercase_text() {
        assertEquals("male", Gender.Male.getName());
        assertEquals("female", Gender.Female.getName());
        assertEquals("", Gender.Unknown.getName());
    }

    // ---------- Casos límite ----------
    @ParameterizedTest
    @ValueSource(strings = {"MALE", "Male", "mAlE"})
    void of_is_case_insensitive_for_male(String value) {
        assertEquals(Gender.Male, Gender.of(value));
    }

    @ParameterizedTest
    @ValueSource(strings = {"FEMALE", "Female", "fEmAlE"})
    void of_is_case_insensitive_for_female(String value) {
        assertEquals(Gender.Female, Gender.of(value));
    }

    @Test
    void of_empty_string_returns_Unknown() {
        assertEquals(Gender.Unknown, Gender.of(""));
    }

    @ParameterizedTest
    @ValueSource(strings = {" male", "male ", "fe male", "males"})
    void of_almost_valid_values_return_Unknown(String value) {
        assertEquals(Gender.Unknown, Gender.of(value));
    }

    @Test
    void of_null_throws_NullPointerException() {
        assertThrows(NullPointerException.class, () -> Gender.of(null));
    }

    // ---------- Caso general ----------
    @ParameterizedTest
    @ValueSource(strings = {"other", "x", "non-binary", "123"})
    void of_any_other_value_returns_Unknown(String value) {
        assertEquals(Gender.Unknown, Gender.of(value));
    }

    @Test
    void of_getName_roundtrip_for_every_value() {
        for (Gender g : Gender.values())
            assertEquals(g, Gender.of(g.getName()));
    }
}
