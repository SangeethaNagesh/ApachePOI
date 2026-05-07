# AGENTS.md - ApachePoiPoc

## Architecture Overview
This is a Spring Boot 4.0.6 application for Excel file processing using Apache POI. The app exposes a REST API to upload XLSX files and parse them into JSON data structures.

Key components:
- `ApachePoiPocApplication.java`: Main Spring Boot entry point
- `ExcelController.java`: REST controller handling `/api/excel/upload` endpoint
- Data flow: MultipartFile → POI Workbook → Sheet → Rows → Cells → List<Map<String, Object>>

## Build & Run
- Build: `./mvnw clean compile` (or `mvnw.cmd` on Windows)
- Run: `./mvnw spring-boot:run`
- Test: `./mvnw test` (runs `ApachePoiPocApplicationTests.java`)

## Code Patterns
- **Package Structure**: `com.example.ApachePoiPoc` - all classes in single package
- **Controller Conventions**: `@RestController` with `@RequestMapping("/api/excel")`, methods use `@PostMapping`
- **Excel Parsing**: Uses `XSSFWorkbook` for XLSX, reads sheet 0, header row 0, data rows 1+
- **Cell Handling**: `getCellValue()` method handles STRING, NUMERIC (with date check), BOOLEAN types; defaults to empty string
- **Data Structure**: Returns `List<Map<String, Object>>` with `LinkedHashMap` preserving column order
- **Dependencies**: Apache POI 5.2.5 for Excel, Jackson 2.17.0 for JSON (managed by Spring Boot)

## Key Files
- `pom.xml`: Maven config with Spring Boot parent, POI and Jackson deps
- `ExcelController.java`: Core logic for file upload and parsing
- `application.properties`: Basic config (app name only)

## Integration Points
- File upload via Spring's `MultipartFile`
- POI for Excel reading, no external services
- JSON response via Spring's default Jackson integration</content>
<parameter name="filePath">C:\Users\sange\Downloads\ApachePoiPoc\ApachePoiPoc\AGENTS.md
