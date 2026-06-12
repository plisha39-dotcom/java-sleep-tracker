package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.function.BadQualitySessionsAnalysis;

import java.time.LocalDateTime;
import java.util.List;

public class BadQualitySessionsAnalysisTest {

    @Test
    void testAnalyzeReturnsBadQualitySessionsCountWhenSessionsListHasBadSessions() {
        BadQualitySessionsAnalysis sessionsAnalysis = new BadQualitySessionsAnalysis();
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

        Assertions.assertEquals(2L, result.getValue());
        Assertions.assertEquals("Количество сессий с плохим качеством сна", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsZeroWhenSessionsListHasNoBadSessions() {
        BadQualitySessionsAnalysis sessionsAnalysis = new BadQualitySessionsAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 23, 0),
                LocalDateTime.of(2025, 10, 2, 7, 0),
                SleepQuality.NORMAL);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 21, 0),
                LocalDateTime.of(2025, 10, 3, 7, 0),
                SleepQuality.NORMAL);
        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 22, 0),
                LocalDateTime.of(2025, 10, 4, 7, 0),
                SleepQuality.GOOD);
        List<SleepingSession> sessions = List.of(session, session1, session2);

        SleepAnalysisResult<?> result = sessionsAnalysis.analyze(sessions);

        Assertions.assertEquals(0L, result.getValue());
        Assertions.assertEquals("Количество сессий с плохим качеством сна", result.getDescription());
    }
}
