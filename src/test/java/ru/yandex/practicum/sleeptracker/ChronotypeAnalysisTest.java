package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.function.ChronotypeAnalysis;

import java.time.LocalDateTime;
import java.util.List;

public class ChronotypeAnalysisTest {

    @Test
    void testAnalyzeReturnsOwlWhenOwlSessionsAreMajority() {
        ChronotypeAnalysis analysis = new ChronotypeAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 23, 30),
                LocalDateTime.of(2025, 10, 2, 9, 30),
                SleepQuality.NORMAL);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 0, 30),
                LocalDateTime.of(2025, 10, 2, 10, 0),
                SleepQuality.NORMAL);
        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 21, 30),
                LocalDateTime.of(2025, 10, 4, 6, 30),
                SleepQuality.GOOD);
        List<SleepingSession> sessions = List.of(session, session1, session2);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(Chronotype.OWL, result.getValue());
        Assertions.assertEquals("Хронотип пользователя", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsLarkWhenLarkSessionsAreMajority() {
        ChronotypeAnalysis analysis = new ChronotypeAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 21, 30),
                LocalDateTime.of(2025, 10, 2, 6, 30),
                SleepQuality.NORMAL);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 21, 0),
                LocalDateTime.of(2025, 10, 3, 6, 0),
                SleepQuality.NORMAL);
        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 23, 30),
                LocalDateTime.of(2025, 10, 4, 9, 30),
                SleepQuality.GOOD);
        List<SleepingSession> sessions = List.of(session, session1, session2);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(Chronotype.LARK, result.getValue());
        Assertions.assertEquals("Хронотип пользователя", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsPigeonWhenTieExists() {
        ChronotypeAnalysis analysis = new ChronotypeAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 21, 30),
                LocalDateTime.of(2025, 10, 2, 6, 30),
                SleepQuality.NORMAL);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 23, 30),
                LocalDateTime.of(2025, 10, 3, 9, 30),
                SleepQuality.NORMAL);
        List<SleepingSession> sessions = List.of(session, session1);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(Chronotype.PIGEON, result.getValue());
        Assertions.assertEquals("Хронотип пользователя", result.getDescription());
    }

    @Test
    void testAnalyzeIgnoresDaySessions() {
        ChronotypeAnalysis analysis = new ChronotypeAnalysis();
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2025, 10, 2, 13, 30),
                LocalDateTime.of(2025, 10, 2, 14, 30),
                SleepQuality.NORMAL);
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 10, 30),
                LocalDateTime.of(2025, 10, 3, 12, 0),
                SleepQuality.NORMAL);
        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2025, 10, 3, 23, 30),
                LocalDateTime.of(2025, 10, 4, 9, 30),
                SleepQuality.GOOD);
        List<SleepingSession> sessions = List.of(session, session1, session2);

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(Chronotype.OWL, result.getValue());
        Assertions.assertEquals("Хронотип пользователя", result.getDescription());
    }

    @Test
    void testAnalyzeReturnsPigeonWhenSessionsListIsEmpty() {
        ChronotypeAnalysis analysis = new ChronotypeAnalysis();
        List<SleepingSession> sessions = List.of();

        SleepAnalysisResult<?> result = analysis.analyze(sessions);

        Assertions.assertEquals(Chronotype.PIGEON, result.getValue());
        Assertions.assertEquals("Хронотип пользователя", result.getDescription());
    }
}
