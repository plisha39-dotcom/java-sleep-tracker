package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class TotalSessionsAnalysis implements SleepAnalysisFunction {
    public SleepAnalysisResult<?> analyze(List<SleepingSession> sessions) {
        Integer count = sessions.size();
        String description = "Всего сессий сна";
        SleepAnalysisResult<Integer> result = new SleepAnalysisResult<>(description, count);
        return result;
    }
}
