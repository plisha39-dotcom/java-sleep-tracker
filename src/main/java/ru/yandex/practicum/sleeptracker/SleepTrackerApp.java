package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.function.AverageDurationAnalysis;
import ru.yandex.practicum.sleeptracker.function.BadQualitySessionsAnalysis;
import ru.yandex.practicum.sleeptracker.function.ChronotypeAnalysis;
import ru.yandex.practicum.sleeptracker.function.MaxDurationAnalysis;
import ru.yandex.practicum.sleeptracker.function.MinDurationAnalysis;
import ru.yandex.practicum.sleeptracker.function.SleepAnalysisFunction;
import ru.yandex.practicum.sleeptracker.function.SleeplessNightsAnalysis;
import ru.yandex.practicum.sleeptracker.function.TotalSessionsAnalysis;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class SleepTrackerApp {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Не передан путь к файлу с логом сна");
            return;
        }
        String filePathString = args[0];
        Path filePath = Path.of(filePathString);
        SleepLogReader reader = new SleepLogReader();
        List<SleepAnalysisFunction> analysisFunctions = List.of(new TotalSessionsAnalysis(),
                new MinDurationAnalysis(),
                new MaxDurationAnalysis(),
                new AverageDurationAnalysis(),
                new BadQualitySessionsAnalysis(),
                new SleeplessNightsAnalysis(),
                new ChronotypeAnalysis());
        try {
            List<SleepingSession> sessions = reader.readFile(filePath);
            analysisFunctions.forEach(function -> {
                SleepAnalysisResult<?> result = function.analyze(sessions);
                System.out.println(result.getDescription() + ": " + result.getValue());
            });
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректный формат файла: " + e.getMessage());
        }
    }
}