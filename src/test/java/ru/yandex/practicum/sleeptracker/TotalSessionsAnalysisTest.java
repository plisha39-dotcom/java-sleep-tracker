package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.function.TotalSessionsAnalysis;

import java.time.LocalDateTime;
import java.util.List;

public class TotalSessionsAnalysisTest {

    @Test
    void testAnalyzeReturnsSessionsCountWhenSessionsListHasElements() {
        TotalSessionsAnalysis sessionsAnalysis = new TotalSessionsAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 23, 0),
                LocalDateTime.of(2025, 10, 2, 7, 0),
                SleepQuality.BAD);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 23, 0),
                LocalDateTime.of(2025, 10, 3, 7, 0),
                SleepQuality.NORMAL);
        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 23, 0),
                LocalDateTime.of(2025, 10, 4, 7, 0),
                SleepQuality.BAD);
        List<SleepingSession> sessions = List.of(session, session1, session2);

        SleepAnalysisResult<?> result = sessionsAnalysis.analyze(sessions);

        Assertions.assertEquals(3, result.getValue());
        Assertions.assertEquals("Всего сессий сна", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsZeroWhenSessionsListIsEmpty() {
        TotalSessionsAnalysis sessionsAnalysis = new TotalSessionsAnalysis();
        List<SleepingSession> sessions = List.of();

        SleepAnalysisResult<?> result = sessionsAnalysis.analyze(sessions);

        Assertions.assertEquals(0, result.getValue());
        Assertions.assertEquals("Всего сессий сна", result.getDescription());
    }
}
