package com.automation.core.utils.file;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FileUtilsTest {
    @Test
    public void getAllFilesFromDirectory() {
        // Arrange
        String directoryPath = "src/test/resources";
        // Act
        var files = FileUtils.getAllFilesFromDirectory(directoryPath);
        // Assert
        Assertions.assertFalse(files.isEmpty());
    }
}
