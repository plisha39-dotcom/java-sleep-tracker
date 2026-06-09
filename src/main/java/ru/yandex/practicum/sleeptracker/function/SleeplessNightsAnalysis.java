package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;
import ru.yandex.practicum.sleeptracker.util.SleepIntervalUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Stream;

public class SleeplessNightsAnalysis implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        String description = "Количество бессонных ночей";
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>(description, 0L);
        }
        SleepingSession firstSession = sessions.getFirst();
        SleepingSession lastSession = sessions.getLast();
        LocalDate firstNightDate = firstSession.getStartTime().toLocalDate();
        LocalTime firstNightTime = firstSession.getStartTime().toLocalTime();
        if (firstNightTime.isAfter(LocalTime.of(12, 0))) {
            firstNightDate = firstNightDate.plusDays(1);
        }
        LocalDate lastNightDate = lastSession.getEndTime().toLocalDate();
        long sleeplessNightCount = Stream.iterate(firstNightDate, date -> date.plusDays(1))
                .limit(ChronoUnit.DAYS.between(firstNightDate, lastNightDate) + 1)
                .filter(date -> isSleeplessNight(date, sessions))
                .count();
        return new SleepAnalysisResult<>(description, sleeplessNightCount);
    }

    private boolean isSleeplessNight(LocalDate nightDate, List<SleepingSession> sessions) {
        LocalDateTime nightStart = nightDate.atStartOfDay();
        LocalDateTime nightEnd = nightDate.atTime(6, 0);
        return sessions.stream()
                .noneMatch(session -> SleepIntervalUtils.intersects(session, nightStart, nightEnd));
    }
}
