package org.example.model;

import java.time.LocalDate;

import static org.example.model.Checks.*;

public class PracticeSession extends Session {
    private final String goal;

    public PracticeSession(int id,
                           String trackName,
                           String carName,
                           LocalDate date,
                           Weather weather,
                           double bestLapSeconds,
                           int lapsCount,
                           String goal) {
        super(id, trackName, carName, date, weather, bestLapSeconds, lapsCount);
        this.goal = requireNonNullNonBlank(goal, "Goal");
    }

    public String getGoal() {
        return goal;
    }

    @Override
    public SessionType getSessionType() {
        return SessionType.PRACTICE;
    }

    @Override
    public String toString() {
        return super.toString() + " | goal: " + goal;
    }
}
