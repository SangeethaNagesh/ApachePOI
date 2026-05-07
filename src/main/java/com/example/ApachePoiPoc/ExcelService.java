package com.example.ApachePoiPoc;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExcelService {

    public List<Map<String, Object>> parseExcel(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException(
                    "File is required and cannot be empty");
        }

        String contentType = file.getContentType();
        String originalFilename = file.getOriginalFilename();

        if (contentType == null ||
                !contentType.equals(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet") ||
                originalFilename == null ||
                !originalFilename.toLowerCase().endsWith(".xlsx")) {

            throw new RuntimeException(
                    "Only Excel files (.xlsx) are allowed");
        }

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            List<Map<String, Object>> dataList =
                    new ArrayList<>();

            Sheet sheet = workbook.getSheetAt(0);

            Row headerRow = sheet.getRow(0);

            if (headerRow == null) {
                throw new RuntimeException(
                        "Excel file must have a header row");
            }

            List<String> headers = new ArrayList<>();

            for (Cell cell : headerRow) {
                headers.add(cell.getStringCellValue());
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row != null) {

                    Map<String, Object> rowData =
                            new LinkedHashMap<>();

                    for (int j = 0; j < headers.size(); j++) {

                        Cell cell = row.getCell(j);

                        rowData.put(
                                headers.get(j),
                                getCellValue(cell)
                        );
                    }

                    dataList.add(rowData);
                }
            }

            return dataList;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to parse Excel file: " + e.getMessage());
        }
    }

    private Object getCellValue(Cell cell) {

        if (cell == null) {
            return null;
        }

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                }
                return cell.getNumericCellValue();

            case BOOLEAN:
                return cell.getBooleanCellValue();

            default:
                return "";
        }
    }
}
