package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.ValidHost;

import java.time.LocalDate;

import static org.example.model.Checks.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = PracticeSession.class, name = "PRACTICE"),
        @JsonSubTypes.Type(value = QualifyingSession.class, name = "QUALIFYING"),
        @JsonSubTypes.Type(value = RaceSession.class, name = "RACE"),
})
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
        this.id = requirePositive(id, "Id");
        this.trackName = requireNonNullNonBlank(trackName, "Track");
        this.carName = requireNonNullNonBlank(carName, "Car");
        this.date = requireNonNull(date, "Date");
        this.weather = requireNonNull(weather, "Weather");
        this.bestLapSeconds = requirePositive(bestLapSeconds, "Best Lap");
        this.lapsCount = requireNonNegative(lapsCount, "Laps Count");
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
        this.bestLapSeconds = requirePositive(bestLapSeconds, "Best Lap");
    }

    public void setLapsCount(int lapsCount) {
        this.lapsCount = requireNonNegative(lapsCount, "Laps Count");
    }

    @JsonIgnore
    public abstract SessionType getSessionType();

    @Override
    public String toString() {
        return "[%s] %s | %s | %s | %s | best %.3f s | %d laps".formatted(
                getSessionType(), trackName, carName, date, weather, bestLapSeconds, lapsCount);
    }
}
