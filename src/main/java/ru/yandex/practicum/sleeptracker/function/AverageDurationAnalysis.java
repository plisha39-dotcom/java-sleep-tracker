package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.Duration;
import java.util.List;

public class AverageDurationAnalysis implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        String description = "Средняя продолжительность сна в минутах";
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>(description, 0.0);
        }
        double averageDuration = sessions.stream()
                .mapToDouble(session ->
                        Duration.between(session.getStartTime(), session.getEndTime()).toMinutes())
                .average()
                .getAsDouble();
        return new SleepAnalysisResult<>(description, averageDuration);
    }
}
