package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MinDurationAnalysis implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        String description = "Минимальная продолжительность сна в минутах";
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>(description, 0L);
        }
        long minDuration = sessions.stream()
                .mapToLong(session ->
                        Duration.between(session.getStartTime(), session.getEndTime()).toMinutes())
                .min()
                .getAsLong();
        return new SleepAnalysisResult<Long>(description, minDuration);
    }
}
