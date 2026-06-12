package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class SleepLogReaderTest {
    @TempDir
    Path tempDir;

    @Test
    void testReadFileReturnsSessionsWhenFileHasValidLines() throws IOException {
        Path testFile = tempDir.resolve("sleep-log.txt");
        Files.write(testFile, List.of("11.10.25 23:10;12.10.25 07:00;BAD",
                "30.10.25 23:50;31.10.25 06:30;GOOD"));
        SleepLogReader reader = new SleepLogReader();

        List<SleepingSession> sessions = reader.readFile(testFile);

        Assertions.assertEquals(2, sessions.size());
        Assertions.assertEquals(
                LocalDateTime.of(2025, 10, 11, 23, 10),
                sessions.get(0).getStartTime()
        );
        Assertions.assertEquals(
                LocalDateTime.of(2025, 10, 12, 7, 0),
                sessions.get(0).getEndTime()
        );
        Assertions.assertEquals(SleepQuality.BAD, sessions.get(0).getQuality());
    }

    @Test
    void testReadFileThrowsExceptionWhenLineHasInvalidFormat() throws IOException {
        Path testFile = tempDir.resolve("sleep-log.txt");
        Files.write(testFile, List.of("11.10.25 23:10;12.10.25 07:00"));
        SleepLogReader reader = new SleepLogReader();

        Assertions.assertThrows(IllegalArgumentException.class,() ->
        reader.readFile(testFile));
    }
}
