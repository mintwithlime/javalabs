package org.example.model;

import java.time.LocalDate;

public final class SessionFactory {
    private SessionFactory() {}

    public static Session createPractice(int id,
                                         String trackName,
                                         String carName,
                                         LocalDate date,
                                         Weather weather,
                                         double bestLapSeconds,
                                         int lapsCount,
                                         String goal) {
        return new PracticeSession(id, trackName, carName, date, weather, bestLapSeconds, lapsCount, goal);
    }

    public static Session createQualifying(int id,
                                           String trackName,
                                           String carName,
                                           LocalDate date,
                                           Weather weather,
                                           double bestLapSeconds,
                                           int lapsCount,
                                           int gridPosition) {
        return new QualifyingSession(id, trackName, carName, date, weather, bestLapSeconds, lapsCount, gridPosition);
    }

    public static Session createRace(int id,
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
        return new RaceSession(id, trackName, carName, date, weather, bestLapSeconds,  lapsCount, startPosition, finishPosition, pitStopsCount, dnf);
    }
}
