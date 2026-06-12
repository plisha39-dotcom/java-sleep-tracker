package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.function.SleeplessNightsAnalysis;

import java.time.LocalDateTime;
import java.util.List;

public class SleeplessNightsAnalysisTest {

    @Test
    void testAnalyzeReturnsZeroWhenNightSleepExists() {
        SleeplessNightsAnalysis analysis = new SleeplessNightsAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 23, 0),
                LocalDateTime.of(2025, 10, 2, 7, 0),
                SleepQuality.BAD);
        List<SleepingSession> sessions = List.of(session);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(0L, result.getValue());
        Assertions.assertEquals("Количество бессонных ночей", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsOneWhenOnlyDaySleepExists() {
        SleeplessNightsAnalysis analysis = new SleeplessNightsAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 7, 0),
                LocalDateTime.of(2025, 10, 2, 11, 0),
                SleepQuality.BAD);
        List<SleepingSession> sessions = List.of(session);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(1L, result.getValue());
        Assertions.assertEquals("Количество бессонных ночей", result.getDescription());
    }

    @Test
    void testAnalyzeCountsSleeplessNightBetweenTwoSleepNights() {
        SleeplessNightsAnalysis analysis = new SleeplessNightsAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 23, 0),
                LocalDateTime.of(2025, 10, 2, 7, 0),
                SleepQuality.BAD);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 23, 0),
                LocalDateTime.of(2025, 10, 4, 7, 0),
                SleepQuality.BAD);
        List<SleepingSession> sessions = List.of(session, session1);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(1L, result.getValue());
        Assertions.assertEquals("Количество бессонных ночей", result.getDescription());
    }

    @Test
    void testAnalyzeHandlesMonthTransition() {
        SleeplessNightsAnalysis analysis = new SleeplessNightsAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 31, 23, 0),
                LocalDateTime.of(2025, 11, 1, 7, 0),
                SleepQuality.BAD);
        List<SleepingSession> sessions = List.of(session);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(0L, result.getValue());
        Assertions.assertEquals("Количество бессонных ночей", result.getDescription());
    }
}
