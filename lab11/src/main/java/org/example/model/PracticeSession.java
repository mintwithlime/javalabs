package org.example.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

import static org.example.model.Checks.*;

public class PracticeSession extends Session {
    private final String goal;

    @JsonCreator
    public PracticeSession(@JsonProperty("id") int id,
                           @JsonProperty("trackName") String trackName,
                           @JsonProperty("carName") String carName,
                           @JsonProperty("date") LocalDate date,
                           @JsonProperty("weather" )Weather weather,
                           @JsonProperty("bestLapSeconds") double bestLapSeconds,
                           @JsonProperty("lapsCount") int lapsCount,
                           @JsonProperty("goal") String goal) {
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
