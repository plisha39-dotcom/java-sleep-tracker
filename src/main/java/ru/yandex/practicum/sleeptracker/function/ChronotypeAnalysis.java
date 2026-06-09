package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.Chronotype;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;
import ru.yandex.practicum.sleeptracker.util.SleepIntervalUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class ChronotypeAnalysis implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        String description = "Хронотип пользователя";
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>(description, Chronotype.PIGEON);
        }

        List<Chronotype> chronotypes = sessions.stream()
                .filter(this::isNightSession)
                .map(this::classifySession)
                .toList();

        long owlCount = chronotypes.stream()
                .filter(type -> type == Chronotype.OWL)
                .count();
        long larkCount = chronotypes.stream()
                .filter(type -> type == Chronotype.LARK)
                .count();
        long pigeonCount = chronotypes.stream()
                .filter(type -> type == Chronotype.PIGEON)
                .count();

        if (owlCount > larkCount && owlCount > pigeonCount) {
            return new SleepAnalysisResult<>(description, Chronotype.OWL);
        } else if (larkCount > owlCount && larkCount > pigeonCount) {
            return new SleepAnalysisResult<>(description, Chronotype.LARK);
        } else {
            return new SleepAnalysisResult<>(description, Chronotype.PIGEON);
        }
    }

    private LocalDate getNightDate(SleepingSession session) {
        if (session.getStartTime().toLocalTime().isAfter(LocalTime.of(12, 0))) {
            return session.getStartTime().toLocalDate().plusDays(1);
        }
        return session.getStartTime().toLocalDate();
    }

    private boolean isNightSession(SleepingSession session) {
        LocalDate nightDate = getNightDate(session);
        LocalDateTime nightStart = nightDate.atStartOfDay();
        LocalDateTime nightEnd = nightDate.atTime(6, 0);
        return SleepIntervalUtils.intersects(session, nightStart, nightEnd);
    }

    private Chronotype classifySession(SleepingSession session) {
        LocalDate nightDate = getNightDate(session);

        LocalDateTime owlSleepBorder = LocalDateTime.of(nightDate.minusDays(1), LocalTime.of(23, 0));
        LocalDateTime owlWakeBorder = LocalDateTime.of(nightDate, LocalTime.of(9, 0));

        LocalDateTime larkSleepBorder = LocalDateTime.of(nightDate.minusDays(1), LocalTime.of(22, 0));
        LocalDateTime larkWakeBorder = LocalDateTime.of(nightDate, LocalTime.of(7, 0));

        if (session.getStartTime().isAfter(owlSleepBorder) && session.getEndTime().isAfter(owlWakeBorder)) {
            return Chronotype.OWL;
        } else if (session.getStartTime().isBefore(larkSleepBorder) && session.getEndTime().isBefore(larkWakeBorder)) {
            return Chronotype.LARK;
        } else {
            return Chronotype.PIGEON;
        }
    }
}
