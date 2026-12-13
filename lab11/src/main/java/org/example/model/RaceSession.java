package org.example.model;

import java.time.LocalDate;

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
        this.startPosition = startPosition;
        this.finishPosition = finishPosition;
        this.pitStopsCount = pitStopsCount;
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
        this.finishPosition = finishPosition;
    }

    public void setPitStopsCount(int pitStopsCount) {
        this.pitStopsCount = pitStopsCount;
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
