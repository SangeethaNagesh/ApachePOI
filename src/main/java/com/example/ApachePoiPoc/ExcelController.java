package com.example.ApachePoiPoc;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;

@RestController
@RequestMapping("/api/excel")
public class ExcelController {

    @PostMapping("/upload")
    public List<Map<String, Object>> uploadExcel(
            @RequestParam("file") MultipartFile file) throws Exception {

        List<Map<String, Object>> dataList = new ArrayList<>();

        InputStream inputStream = file.getInputStream();

        Workbook workbook = new XSSFWorkbook(inputStream);

        Sheet sheet = workbook.getSheetAt(0);

        // Read header row
        Row headerRow = sheet.getRow(0);

        List<String> headers = new ArrayList<>();

        for (Cell cell : headerRow) {
            headers.add(cell.getStringCellValue());
        }

        // Read data rows
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);

            Map<String, Object> rowData = new LinkedHashMap<>();

            for (int j = 0; j < headers.size(); j++) {

                Cell cell = row.getCell(j);

                rowData.put(headers.get(j), getCellValue(cell));
            }

            dataList.add(rowData);
        }

        workbook.close();

        return dataList;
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