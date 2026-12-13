package org.example.model;

import java.time.LocalDate;

import static org.example.model.Checks.*;

public class RaceSession extends Session {
    private final int startPosition;
    private int finishPosition;
    private int pitStopsCount;
    private boolean dnf;

    public RaceSession(int id,
                       String trackName,
                       String carName,
                       LocalDate date,
                       Weather weather,
                       double bestLapSeconds,
                       int lapsCount,
                       int startPosition,
                       int finishPosition,
                       int pitStopsCount,
                       boolean dnf) {
        super(id, trackName, carName, date, weather, bestLapSeconds, lapsCount);
        this.startPosition = requirePosition(startPosition, "Start Position");
        this.finishPosition = requireNonNegative(finishPosition, "Finish Position");
        this.pitStopsCount = requireNonNegative(pitStopsCount, "Pit Stop Count");
        this.dnf = dnf;
    }

    public int getStartPosition() {
        return startPosition;
    }

    public int getFinishPosition() {
        return finishPosition;
    }

    public int getPitStopsCount() {
        return pitStopsCount;
    }

    public boolean isDnf() {
        return dnf;
    }

    @Override
    public SessionType getSessionType() {
        return SessionType.RACE;
    }

    public void setFinishPosition(int finishPosition) {
        this.finishPosition = requireNonNegative(finishPosition, "Finish Position");
    }

    public void setPitStopsCount(int pitStopsCount) {
        this.pitStopsCount = requireNonNegative(pitStopsCount, "Pit Stop Count");
    }

    public void setDnf(boolean dnf) {
        this.dnf = dnf;
    }

    @Override
    public String toString() {
        String finish = dnf ? "DNF" : "P" + finishPosition;
        return super.toString() + " | start P" + startPosition + ", finish " + finish + ", pits " + pitStopsCount;
    }
}
