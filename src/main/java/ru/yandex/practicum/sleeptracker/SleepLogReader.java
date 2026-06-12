package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleepLogReader {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public List<SleepingSession> readFile(Path path) throws IOException, IllegalArgumentException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .map(this::parseLine)
                    .collect(Collectors.toList());
        }
    }

    private SleepingSession parseLine(String line) throws IllegalArgumentException {
        String[] partsLine = line.split(";");
        if (partsLine.length != 3) {
            throw new IllegalArgumentException("Некорректный формат строки: " + line);
        }
        LocalDateTime startTime = LocalDateTime.parse(partsLine[0].trim(), FORMATTER);
        LocalDateTime endTime = LocalDateTime.parse(partsLine[1].trim(), FORMATTER);
        SleepQuality quality = SleepQuality.valueOf(partsLine[2].trim());
        return new SleepingSession(startTime, endTime, quality);
    }
}
