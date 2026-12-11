package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SampleFileLoaderTest {

    @TempDir
    Path tempDir;

    private final SampleFileLoader loader = new SampleFileLoader();
    private final String HEADER = "id;label;source;featureCount;status";

    @Test
    public void loadsValidFileWithUnicode() throws IOException {
        Path file = tempDir.resolve("valid.txt");
        Files.write(file, List.of(
                HEADER,
                "S-101;cat;camera-1;128;READY",
                "S-102;собака;камера-2;256;PROCESSED" // Кириллица
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        assertEquals(2, result.getValidSamples().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("собака", result.getValidSamples().get(1).getLabel());
    }

    @Test
    public void collectsErrorsAndContinuesLoading() throws IOException {
        Path file = tempDir.resolve("mixed.txt");
        Files.write(file, List.of(
                HEADER,
                "S-101;cat;camera-1;128;READY", // Валид
                "S-102;dog;camera-2;128;INVALID_STATUS", // Ошибка статуса
                "S-103;bird;camera-3;abc;READY", // Ошибка числа
                "S-104;;camera-4;128;READY", // Пустое поле
                "S-105;mouse;camera-5;128" // Мало колонок
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        assertEquals(1, result.getValidSamples().size()); // Только S-101
        assertEquals(4, result.getErrors().size()); // Остальные 4 - ошибки
    }

    @Test
    public void throwsDataLoadingExceptionForMissingFile() {
        Path missingFile = tempDir.resolve("does_not_exist.txt");

        DataLoadingException ex = assertThrows(DataLoadingException.class, () -> {
            loader.load(missingFile);
        });

        assertNotNull(ex.getCause()); // Причина (IOException) сохранена
        assertTrue(ex.getMessage().contains("Cannot read file"));
    }
}
