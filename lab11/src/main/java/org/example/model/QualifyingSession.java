package org.example.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

import static org.example.model.Checks.*;

public class QualifyingSession extends Session {
    private int gridPosition;

    @JsonCreator
    public QualifyingSession(@JsonProperty("id") int id,
                             @JsonProperty("trackName") String trackName,
                             @JsonProperty("carName") String carName,
                             @JsonProperty("date") LocalDate date,
                             @JsonProperty("weather" )Weather weather,
                             @JsonProperty("bestLapSeconds") double bestLapSeconds,
                             @JsonProperty("lapsCount") int lapsCount,
                             @JsonProperty("gridPosition") int gridPosition) {
        super(id, trackName, carName, date, weather, bestLapSeconds, lapsCount);
        this.gridPosition = requirePosition(gridPosition, "Grid Position");
    }

    public int getGridPosition() {
        return gridPosition;
    }

    public void setGridPosition(int gridPosition) {
        this.gridPosition = requirePosition(gridPosition, "Grid Position");
    }

    @Override
    public SessionType getSessionType() {
        return SessionType.QUALIFYING;
    }

    @Override
    public String toString() {
        return super.toString() + " | gridPosition P" + gridPosition;
    }
}
