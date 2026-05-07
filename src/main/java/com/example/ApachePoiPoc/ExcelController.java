package com.example.ApachePoiPoc;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;

@RestController
@RequestMapping("/api/excel")
public class ExcelController {

    private final ExcelService excelService;

    public ExcelController(ExcelService excelService) {
        this.excelService = excelService;
    }

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<?>> uploadExcel(
            @RequestParam("file") MultipartFile file) {

        List<Map<String, Object>> data =
                excelService.parseExcel(file);

        ApiResponse<?> response =
                new ApiResponse<>(
                        true,
                        "Excel parsed successfully",
                        data
                );
        return ResponseEntity.ok(response);
    }
}