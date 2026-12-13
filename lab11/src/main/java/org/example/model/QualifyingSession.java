package org.example.model;

import java.time.LocalDate;

import static org.example.model.Checks.*;

public class QualifyingSession extends Session {
    private int gridPosition;

    public QualifyingSession(int id,
                             String trackName,
                             String carName,
                             LocalDate date,
                             Weather weather,
                             double bestLapSeconds,
                             int lapsCount,
                             int gridPosition) {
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
