package ru.yandex.practicum.sleeptracker.util;

import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDateTime;

public class SleepIntervalUtils {
    private SleepIntervalUtils() {

    }

    public static boolean intersects(SleepingSession session, LocalDateTime intervalStart, LocalDateTime intervalEnd) {
        return session.getStartTime().isBefore(intervalEnd)
                && session.getEndTime().isAfter(intervalStart);
    }
}
