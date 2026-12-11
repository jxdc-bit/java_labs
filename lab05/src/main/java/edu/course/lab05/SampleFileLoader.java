package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SampleFileLoader {
    public LoadResult load(Path path) {
        LoadResult result = new LoadResult();
        List<String> lines;

        // Чтение файла, сохраняя причину (cause), если файл недоступен
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Cannot read file: " + path, e);
        }

        if (lines.isEmpty()) {
            return result;
        }

        // Проверка заголовка
        String expectedHeader = "id;label;source;featureCount;status";
        if (!lines.get(0).equals(expectedHeader)) {
            throw new DataLoadingException("Invalid header in file: " + path, null);
        }

        // Обработка строк (начиная со второй)
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            int lineNumber = i + 1; // Номер строки в файле
            String[] parts = line.split(";", -1); // -1 сохраняет пустые строки в конце

            if (parts.length != 5) {
                result.getErrors().add(new ValidationError(lineNumber, "row", "Expected 5 columns, got " + parts.length));
                continue;
            }

            String id = parts[0].trim();
            String label = parts[1].trim();
            String source = parts[2].trim();
            String featureStr = parts[3].trim();
            String statusStr = parts[4].trim();

            if (id.isEmpty() || label.isEmpty() || source.isEmpty() || featureStr.isEmpty() || statusStr.isEmpty()) {
                result.getErrors().add(new ValidationError(lineNumber, "row", "Empty field found"));
                continue;
            }

            int featureCount;
            try {
                featureCount = Integer.parseInt(featureStr);
                if (featureCount < 0) {
                    result.getErrors().add(new ValidationError(lineNumber, "featureCount", "Must be non-negative"));
                    continue;
                }
            } catch (NumberFormatException e) {
                result.getErrors().add(new ValidationError(lineNumber, "featureCount", "Invalid number format"));
                continue;
            }

            SampleStatus status;
            try {
                status = SampleStatus.valueOf(statusStr);
            } catch (IllegalArgumentException e) {
                result.getErrors().add(new ValidationError(lineNumber, "status", "Unknown status: " + statusStr));
                continue;
            }

            // Если всё хорошо, добавляю в результат
            result.getValidSamples().add(new DataSample(id, label, source, featureCount, status));
        }

        return result;
    }
}
