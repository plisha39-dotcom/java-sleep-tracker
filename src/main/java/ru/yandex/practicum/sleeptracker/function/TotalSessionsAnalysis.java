package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

public class TotalSessionsAnalysis implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        Integer count = sessions.size();
        String description = "Всего сессий сна";
        SleepAnalysisResult<Integer> result = new SleepAnalysisResult<>(description, count);
        return result;
    }
}
