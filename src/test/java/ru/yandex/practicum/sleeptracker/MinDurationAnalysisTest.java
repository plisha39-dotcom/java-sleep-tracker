package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.function.MinDurationAnalysis;

import java.time.LocalDateTime;
import java.util.List;

public class MinDurationAnalysisTest {

    @Test
    void testAnalyzeReturnsMinDurationWhenSessionsListHasElements() {
        MinDurationAnalysis sessionsAnalysis = new MinDurationAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 23, 0),
                LocalDateTime.of(2025, 10, 2, 7, 0),
                SleepQuality.BAD);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 21, 0),
                LocalDateTime.of(2025, 10, 3, 7, 0),
                SleepQuality.NORMAL);
        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 22, 0),
                LocalDateTime.of(2025, 10, 4, 7, 0),
                SleepQuality.BAD);
        List<SleepingSession> sessions = List.of(session, session1, session2);

        SleepAnalysisResult<?> result = sessionsAnalysis.analyze(sessions);

        Assertions.assertEquals(480L, result.getValue());
        Assertions.assertEquals("Минимальная продолжительность сна в минутах", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsZeroWhenSessionsListIsEmpty() {
        MinDurationAnalysis sessionsAnalysis = new MinDurationAnalysis();
        List<SleepingSession> sessions = List.of();

        SleepAnalysisResult<?> result = sessionsAnalysis.analyze(sessions);

        Assertions.assertEquals(0L, result.getValue());
        Assertions.assertEquals("Минимальная продолжительность сна в минутах", result.getDescription());
    }
}
