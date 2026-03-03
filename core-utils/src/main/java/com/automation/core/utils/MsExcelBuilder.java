package com.automation.core.utils;

import java.io.FileNotFoundException;

public class MsExcelBuilder {
    private static final String EMPTY_STRING = "";

    private final String templatePath;
    private final String xlsxPath;
    private boolean enableToEdit;

    public MsExcelBuilder(final String templatePath, final String xlsxPath) {
        this.templatePath = templatePath;
        this.xlsxPath = xlsxPath;
        enableToEdit = false;
    }

    public MsExcelBuilder setEnableToEdit(boolean enableToEdit) {
        this.enableToEdit = enableToEdit;
        return this;
    }

    public MsExcel build() throws FileNotFoundException {
        MsExcel msExcel = new MsExcel(templatePath, xlsxPath);
        msExcel.setEnableToEdit(enableToEdit);
        return msExcel;
    }
}
