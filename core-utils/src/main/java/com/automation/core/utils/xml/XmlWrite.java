package com.automation.core.utils.xml;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class XmlWrite {
    private XmlWrite() {
    }

    public static void writeXmlFileFromXlsx(final String xlsxSourcePath,
                                            final String xmlTargetPath,
                                            final String xmlNameToSearch) throws IOException {
        try (FileInputStream fileInputStream = new FileInputStream(xlsxSourcePath);
             ZipInputStream zipInputStream = new ZipInputStream(fileInputStream)) {
            ZipEntry entry;
            while ((entry = zipInputStream.getNextEntry()) != null) {
                if (entry.getName().equals(xmlNameToSearch)) {
                    File sharedStringsFile = new File(xmlTargetPath);
                    Files.copy(zipInputStream, sharedStringsFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    break;
                }
            }
        }
    }
}
