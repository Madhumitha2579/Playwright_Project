package Utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {

    public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);

            return row.getCell(colNum).toString();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Map<String, String> getRowData(String filePath, String sheetName, int rowNum) {

        Map<String, String> data = new HashMap<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            Row headerRow = sheet.getRow(0);
            Row dataRow = sheet.getRow(rowNum);

            for (int i = 0; i < headerRow.getLastCellNum(); i++) {

                String key = headerRow.getCell(i).toString();
                Cell cell = dataRow.getCell(i);

                String value;

                if (cell.getCellType() == CellType.NUMERIC) {
                    value = String.valueOf((int) cell.getNumericCellValue());
                } else {
                    value = cell.toString().trim();
                }

                data.put(key, value);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return data;
    }
}