package com.automation.core.utils.txt;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

public class TxtFileHandler {

    /**
     * Creates a text file if it doesn't exist and appends a line of data to it.
     *
     * @param filePath     The path to the text file.
     * @param dataToAppend The line of data to append to the file.
     * @throws IOException If an I/O error occurs.
     */
    public static void createAndAppendLineToFile(String filePath, String dataToAppend) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            // Append data to the file
            writer.write(dataToAppend);
        }
    }

    public static void createAndAppendLargeFile(String filePath, List<String> dataToAppendList) throws IOException {
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            for (String dataToAppend : dataToAppendList) {
                // Append data to the file
                writer.write(dataToAppend);
                writer.newLine(); // Add a newline after each line of data
            }
        }
    }

    public static String findLineInTextFile(String filePath, String targetToFind) throws IOException {
        Path path = Paths.get(filePath);
        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .filter(line -> line.contains(targetToFind))
                    .findFirst()
                    .orElse("Target line not found in the file.");
        }
    }

    public static List<String> findLinesInTextFile(String filePath, String targetToFind) throws IOException {
        Path path = Paths.get(filePath);
        try (Stream<String> lines = Files.lines(path)) {
            return lines.filter(line -> line.contains(targetToFind)).toList();
        }
    }

    public static Stream<String> readLinesFromFile(Path filePath) throws IOException {
        return Files.lines(filePath);
    }
}
