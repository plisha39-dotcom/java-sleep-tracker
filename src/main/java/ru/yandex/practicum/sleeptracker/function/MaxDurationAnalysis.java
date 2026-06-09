package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MaxDurationAnalysis implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        String description = "Максимальная продолжительность сна в минутах";
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>(description, 0L);
        }
        long maxDuration = sessions.stream()
                .mapToLong(session ->
                        Duration.between(session.getStartTime(), session.getEndTime()).toMinutes())
                .max()
                .getAsLong();
        return new SleepAnalysisResult<Long>(description, maxDuration);
    }
}
