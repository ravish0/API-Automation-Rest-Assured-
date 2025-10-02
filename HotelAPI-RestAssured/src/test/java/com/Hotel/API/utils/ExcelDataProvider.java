package com.Hotel.API.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelDataProvider {

    @DataProvider(name = "userData")
    public static Object[][] getUserData() {
        List<String[]> rows = new ArrayList<>();
        try (InputStream is = ExcelDataProvider.class.getClassLoader().getResourceAsStream("Data.xlsx");
             Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> itr = sheet.iterator();
            // skip header
            if (itr.hasNext()) itr.next();
            while (itr.hasNext()) {
                Row row = itr.next();
                String userId = getCellAsString(row,0);
                String emailId = getCellAsString(row,1);
                String aadhaar = getCellAsString(row,2);
                String firstName = getCellAsString(row,3);
                String lastName = getCellAsString(row,4);
                String phone = getCellAsString(row,5);
                String gender = getCellAsString(row,6);
                rows.add(new String[]{userId,emailId,aadhaar,firstName,lastName,phone,gender});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Object[][] out = new Object[rows.size()][7];
        for (int i=0;i<rows.size();i++) out[i] = rows.get(i);
        return out;
    }

    private static String getCellAsString(Row row, int idx) {
        try {
            Cell c = row.getCell(idx);
            if (c == null) return "";
            c.setCellType(CellType.STRING);
            return c.getStringCellValue();
        } catch (Exception e) {
            return "";
        }
    }
}
