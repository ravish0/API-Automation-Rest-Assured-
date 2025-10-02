package com.Hotel.API.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelReader {
    public static List<String[]> readSheet(String resourcePath) {
        List<String[]> rows = new ArrayList<>();
        try (InputStream is = ExcelReader.class.getClassLoader().getResourceAsStream(resourcePath);
             Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> itr = sheet.iterator();
            while (itr.hasNext()) {
                Row row = itr.next();
                List<String> cells = new ArrayList<>();
                row.forEach(cell -> {
                    cell.setCellType(CellType.STRING);
                    cells.add(cell.getStringCellValue());
                });
                rows.add(cells.toArray(new String[0]));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rows;
    }
}
