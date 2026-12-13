package org.example.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class SessionTest {

    private static final LocalDate DATE = LocalDate.of(2026, 12, 11);

    @Test
    void practiceSessionStoresAllFields() {
        PracticeSession session = new PracticeSession(
                1, "Spa", "Ferrari 296", DATE, Weather.DRY, 88.5, 15, "setup work");

        assertAll(
                () -> assertEquals(1, session.getId()),
                () -> assertEquals("Spa", session.getTrackName()),
                () -> assertEquals("Ferrari 296", session.getCarName()),
                () -> assertEquals(DATE, session.getDate()),
                () -> assertEquals(Weather.DRY, session.getWeather()),
                () -> assertEquals(88.5, session.getBestLapSeconds()),
                () -> assertEquals(15, session.getLapsCount()),
                () -> assertEquals("setup work", session.getGoal())
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, 0, -0.001})
    void rejectsNonPositiveBestLap(double bestLap) {
        assertThrows(ValidationException.class, () -> new PracticeSession(
                1, "Spa", "Ferrari", DATE, Weather.DRY, bestLap, 10, "goal"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void rejectsBlankTrackName(String track) {
        assertThrows(ValidationException.class, () -> new PracticeSession(
                1, track, "Ferrari", DATE, Weather.DRY, 88.5, 10, "goal"));
    }

    @Test
    void rejectsNegativeLapsCount() {
        assertThrows(ValidationException.class, () -> new PracticeSession(
                1, "Spa", "Ferrari", DATE, Weather.DRY, 88.5, -1, "goal"));
    }

    @Test
    void allowsZeroLapsForFreshSession() {
        PracticeSession session = new PracticeSession(
                1, "Spa", "Ferrari", DATE, Weather.DRY, 88.5, 0, "goal");

        assertEquals(0, session.getLapsCount());
    }

    @Test
    void factoryCreatesCorrectSubclassForEachType() {
        Session practice = SessionFactory.createPractice(1, "Spa", "F", DATE, Weather.DRY, 88.0, 10, "goal");
        Session qualifying = SessionFactory.createQualifying(2, "Monza", "P", DATE, Weather.WET, 90.0, 8, 3);
        Session race = SessionFactory.createRace(3, "Monza", "P", DATE, Weather.WET, 91.0, 20, 3, 1, 2, false);

        assertAll(
                () -> assertInstanceOf(PracticeSession.class, practice),
                () -> assertEquals(SessionType.PRACTICE, practice.getSessionType()),
                () -> assertInstanceOf(QualifyingSession.class, qualifying),
                () -> assertEquals(SessionType.QUALIFYING, qualifying.getSessionType()),
                () -> assertInstanceOf(RaceSession.class, race),
                () -> assertEquals(SessionType.RACE, race.getSessionType())
        );
    }

    @Test
    void toStringContainsTypeAndTrack() {
        Session race = SessionFactory.createRace(3, "Monza", "Porsche", DATE, Weather.WET, 91.0, 20, 3, 1, 2, false);

        String text = race.toString();

        assertTrue(text.contains("[RACE]"));
        assertTrue(text.contains("Monza"));
    }
}
