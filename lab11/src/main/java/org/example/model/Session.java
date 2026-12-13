package org.example.model;

import java.time.LocalDate;

public abstract class Session {
    private final int id;
    private final String trackName;
    private final String carName;
    private final LocalDate date;
    private final Weather weather;
    private double bestLapSeconds;
    private int lapsCount;

    protected Session(int id,
                      String trackName,
                      String carName,
                      LocalDate date,
                      Weather weather,
                      double bestLapSeconds,
                      int lapsCount) {
        this.id = id;
        this.trackName = trackName;
        this.carName = carName;
        this.date = date;
        this.weather = weather;
        this.bestLapSeconds = bestLapSeconds;
        this.lapsCount = lapsCount;
    }

    public int getId() {
        return id;
    }

    public String getTrackName() {
        return trackName;
    }

    public String getCarName() {
        return carName;
    }

    public LocalDate getDate() {
        return date;
    }

    public Weather getWeather() {
        return weather;
    }

    public double getBestLapSeconds() {
        return bestLapSeconds;
    }

    public int getLapsCount() {
        return lapsCount;
    }

    public void setBestLapSeconds(double bestLapSeconds) {
        this.bestLapSeconds = bestLapSeconds;
    }

    public void setLapsCount(int lapsCount) {
        this.lapsCount = lapsCount;
    }

    public abstract SessionType getSessionType();

    @Override
    public String toString() {
        return "[%s] %s | %s | %s | %s | best %.3f s | %d laps".formatted(
                getSessionType(), trackName, carName, date, weather, bestLapSeconds, lapsCount);
    }
}
