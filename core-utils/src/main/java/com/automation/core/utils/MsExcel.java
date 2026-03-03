package com.automation.core.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;

public final class MsExcel {
    private static final Logger LOGGER = LogManager.getLogger(MsExcel.class.getSimpleName());
    private final File templateXlsxFile;
    private final File xlsxFile;
    private Workbook wb;
    private boolean enableToEdit;
    /**
     * Private constructor for {@link MsExcel} utility class.
     */
    MsExcel(final String templatePath, final String xlsxPath) throws FileNotFoundException {
        templateXlsxFile = new File(templatePath);
        if (!templateXlsxFile.exists()) {
            throw new FileNotFoundException(String.format("Template File not found: %s", templateXlsxFile.getName()));
        }
        xlsxFile = new File(xlsxPath);
        enableToEdit = false;
    }

    void setEnableToEdit(boolean enableToEdit) {
        this.enableToEdit = enableToEdit;
    }

    public void createXlsxWithTemplateAsBase() {
        try {
            Files.copy(templateXlsxFile.toPath(), xlsxFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            if (enableToEdit) {
                wb = WorkbookFactory.create(xlsxFile);
            }
        } catch (IOException e) {
            LOGGER.warn("Problem while copying the file", e);
        }
    }

    public void removeRow(final String sheetName, final int rowInt) {
        Sheet sheet = wb.getSheet(sheetName);
        Row row = sheet.getRow(rowInt);
        sheet.removeRow(row);
    }


    public void setValue(final String sheetName, final int rowIndex, final int column, final String value) {
        Row row = getRow(sheetName, rowIndex);
        try {
            row.getCell(column).setCellValue(value);
        } catch (NullPointerException e) {
            row.createCell(column);
            row.getCell(column).setCellValue(value);
        }
    }

    public void setValue(final String sheetName, final int row, final int column, final int value) {
        Sheet sheet = wb.getSheet(sheetName);
        try {
            sheet.getRow(row).getCell(column).setCellValue(value);
        } catch (NullPointerException e) {
            sheet.getRow(row).createCell(column);
            sheet.getRow(row).getCell(column).setCellValue(value);
        }
    }

    public void setValue(final String sheetName, final int row, final int column, final double value) {
        Sheet sheet = wb.getSheet(sheetName);
        try {
            sheet.getRow(row).getCell(column).setCellValue(value);
        } catch (NullPointerException e) {
            sheet.getRow(row).createCell(column);
            sheet.getRow(row).getCell(column).setCellValue(value);
        }
    }

    public void setValue(final String sheetName, final int row, final int column, final Date value) {
        Sheet sheet = wb.getSheet(sheetName);
        try {
            sheet.getRow(row).getCell(column).setCellValue(value);
        } catch (NullPointerException e) {
            sheet.getRow(row).createCell(column);
            sheet.getRow(row).getCell(column).setCellValue(value);
        }
    }

    public void setValueBetweenColumnRange(final String sheetName,
                                           final int row,
                                           final int columnStart,
                                           final int columnEnd,
                                           final String value) {
        for (int column = columnStart; column <= columnEnd; column++) {
            setValue(sheetName, row, column, value);
        }
    }

    public void setValueBetweenColumnRange(final String sheetName,
                                           final int row,
                                           final int columnStart,
                                           final int columnEnd,
                                           final int value) {
        Sheet sheet = wb.getSheet(sheetName);
        for (int column = columnStart; column <= columnEnd; column++) {
            sheet.getRow(row).getCell(column).setCellValue(value);
        }
    }

    public void setValueBetweenColumnRange(final String sheetName,
                                           final int row,
                                           final int columnStart,
                                           final int columnEnd,
                                           final double value) {
        Sheet sheet = wb.getSheet(sheetName);
        for (int column = columnStart; column <= columnEnd; column++) {
            sheet.getRow(row).getCell(column).setCellValue(value);
        }
    }

    public void setValueBetweenColumnRange(final String sheetName,
                                           final int row,
                                           final int columnStart,
                                           final int columnEnd,
                                           final Date value) {
        Sheet sheet = wb.getSheet(sheetName);
        for (int column = columnStart; column <= columnEnd; column++) {
            sheet.getRow(row).getCell(column).setCellValue(value);
        }
    }

    public void updateXlsx() {
        if (xlsxFile.delete()) {
            try (OutputStream fileOut = new FileOutputStream(xlsxFile)) {
                wb.write(fileOut);
                wb.close();
            } catch (IOException e) {
                LOGGER.warn("Problem while updating the file", e);
            }
        }
    }

    public boolean deleteXlsx() {
        if (xlsxFile.exists()) {
            return xlsxFile.delete();
        }
        return false;
    }

    public void copyRow(String sheetName, int sourceRowNum, int destinationRowNum) {
        Sheet worksheet = wb.getSheet(sheetName);
        // Get the source / new row
        Row newRow = worksheet.createRow(destinationRowNum);
        Row sourceRow = worksheet.getRow(sourceRowNum);

        // Loop through source columns to add to new row
        for (int i = 0; i < sourceRow.getLastCellNum(); i++) {
            // Grab a copy of the old/new cell
            Cell oldCell = sourceRow.getCell(i);
            Cell newCell = newRow.createCell(i);

            // If the old cell is null jump to next cell
            if (oldCell == null) {
                newCell = null;
                continue;
            }

            // Copy style from old cell and apply to new cell
            CellStyle newCellStyle = wb.createCellStyle();
            newCellStyle.cloneStyleFrom(oldCell.getCellStyle());
            ;
            newCell.setCellStyle(newCellStyle);

            // If there is a cell comment, copy
            if (oldCell.getCellComment() != null) {
                newCell.setCellComment(oldCell.getCellComment());
            }

            // If there is a cell hyperlink, copy
            if (oldCell.getHyperlink() != null) {
                newCell.setHyperlink(oldCell.getHyperlink());
            }

            // Set the cell data value
            switch (oldCell.getCellType()) {
                case BLANK:
                    newCell.setCellValue(oldCell.getStringCellValue());
                    break;
                case BOOLEAN:
                    newCell.setCellValue(oldCell.getBooleanCellValue());
                    break;
                case ERROR:
                    newCell.setCellErrorValue(oldCell.getErrorCellValue());
                    break;
                case FORMULA:
                    newCell.setCellFormula(oldCell.getCellFormula());
                    break;
                case NUMERIC:
                    newCell.setCellValue(oldCell.getNumericCellValue());
                    break;
                case STRING:
                    newCell.setCellValue(oldCell.getRichStringCellValue());
                    break;
            }
        }

        // If there are any merged regions in the source row, copy to new row
        for (int i = 0; i < worksheet.getNumMergedRegions(); i++) {
            CellRangeAddress cellRangeAddress = worksheet.getMergedRegion(i);
            if (cellRangeAddress.getFirstRow() == sourceRow.getRowNum()) {
                CellRangeAddress newCellRangeAddress = new CellRangeAddress(newRow.getRowNum(),
                        (newRow.getRowNum() +
                                (cellRangeAddress.getLastRow() - cellRangeAddress.getFirstRow()
                                )),
                        cellRangeAddress.getFirstColumn(),
                        cellRangeAddress.getLastColumn());
                worksheet.addMergedRegion(newCellRangeAddress);
            }
        }
    }

    public static String getValue(String xlsxPath, final String sheetName, final int rowNumber, final int cellNumber) throws IOException {
        FileInputStream fs = new FileInputStream(xlsxPath);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        return sheet.getRow(rowNumber).getCell(cellNumber).toString();
    }

    public int getLastRowNum(final String sheetName) {
        Sheet sheet = wb.getSheet(sheetName);
        for (int i = sheet.getLastRowNum(); i >= 0; i--) {
            Row row = sheet.getRow(i);
            if (row != null) {
                for (Cell cell : row) {
                    if (cell.getCellType() != CellType.BLANK && !cell.toString().trim().isEmpty()) {
                        return i;
                    }
                }
            }
        }
        return -1;
    }

    private Row getRow(String sheetName, int rowNumber) {
        Sheet sheet = wb.getSheet(sheetName);
        Row row = sheet.getRow(rowNumber);
        if (row == null) {
            row = sheet.createRow(rowNumber);
        }
        return row;
    }

    public void updateXlsxWithTemplateAsBase(String sheetName) {
        Sheet sheet = wb.getSheet(sheetName);
        Row sourceRow = sheet.getRow(1);
        if (sourceRow == null) {
            throw new RuntimeException(String.format("The sheet %s does not have a template row", sheetName));
        }
        int targetRowIndex = getLastRowNum(sheetName) + 1;
        Row targetRow = sheet.createRow(targetRowIndex);
        for (int i = 0; i < sourceRow.getLastCellNum(); i++) {
            Cell oldCell = sourceRow.getCell(i);
            Cell newCell = targetRow.createCell(i);

            if (oldCell != null) {
                copyCellValueOnly(oldCell, newCell);
            }
        }
    }

    private void copyCellValueOnly(Cell source, Cell target) {
        switch (source.getCellType()) {
            case STRING -> target.setCellValue(source.getStringCellValue());
            case NUMERIC -> target.setCellValue(source.getNumericCellValue());
            case BOOLEAN -> target.setCellValue(source.getBooleanCellValue());
            case FORMULA -> target.setCellFormula(source.getCellFormula());
            default -> {}
        }
    }
}