package com.example.cryptoanalyzer.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileService {

    public String readFile(String filePath) {
        try {
            return Files.readString(Path.of(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать файл: " + filePath, e);
        }
    }

    public void writeFile(String filePath, String text) {
        try {
            Files.writeString(Path.of(filePath), text);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось записать файл: " + filePath, e);
        }
    }
}