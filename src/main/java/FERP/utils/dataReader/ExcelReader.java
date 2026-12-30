package FERP.utils.dataReader;

import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import FERP.pojos.ComponentData;
import FERP.pojos.ManufacturingComponentData;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    private static final Path TEST_DATA_PATH =
            Paths.get("src", "test", "resources", "test-data");

    private static final DataFormatter FORMATTER =
            new DataFormatter();

    public static List<String[]> getUnits(String excelFileName, String sheetName) {

        List<String[]> units = new ArrayList<>();

        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException(
                    "Excel file not found: " +
                            filePath.toAbsolutePath()
            );
        }

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook(
                             Files.newInputStream(filePath))) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Row 0 = headers
            // Start from Row 1 = first data row
            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String name = FORMATTER.formatCellValue(
                        row.getCell(0)
                ).trim();

                String foreignName = FORMATTER.formatCellValue(
                        row.getCell(1)
                ).trim();

                String code = FORMATTER.formatCellValue(
                        row.getCell(2)
                ).trim();

                // Ignore completely empty rows
                if (name.isEmpty()
                        && foreignName.isEmpty()
                        && code.isEmpty()) {
                    continue;
                }

                units.add(new String[]{
                        name,
                        foreignName,
                        code
                });
            }

        } catch (IOException e) {

            LogsManager.error(
                    "Error reading Excel file: ",
                    filePath.toAbsolutePath().toString(),
                    e.getMessage()
            );

            throw new RuntimeException(
                    "Failed to read Excel file: " +
                            filePath.toAbsolutePath(),
                    e
            );
        }

        return units;
    }

    public static List<String[]> getGroups(String excelFileName, String sheetName) {

        List<String[]> groups = new ArrayList<>();

        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException(
                    "Excel file not found: " +
                            filePath.toAbsolutePath()
            );
        }

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook(
                             Files.newInputStream(filePath))) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Row 0 = headers
            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String name = FORMATTER.formatCellValue(
                        row.getCell(0)
                ).trim();

                String foreignName = FORMATTER.formatCellValue(
                        row.getCell(1)
                ).trim();

                if (name.isEmpty() && foreignName.isEmpty()) {
                    continue;
                }

                groups.add(new String[]{
                        name,
                        foreignName
                });
            }

        } catch (IOException e) {

            LogsManager.error(
                    "Error reading Excel file: ",
                    filePath.toAbsolutePath().toString(),
                    e.getMessage()
            );

            throw new RuntimeException(
                    "Failed to read Excel file: " +
                            filePath.toAbsolutePath(),
                    e
            );
        }

        return groups;
    }
    public static List<String[]> getItems(String excelFileName, String sheetName) {

        List<String[]> items = new ArrayList<>();

        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException(
                    "Excel file not found: " +
                            filePath.toAbsolutePath()
            );
        }

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook(
                             Files.newInputStream(filePath))) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Row 0 = headers
            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String name = FORMATTER.formatCellValue(
                        row.getCell(0)).trim();

                String itemCode = FORMATTER.formatCellValue(
                        row.getCell(1)).trim();

                String foreignName = FORMATTER.formatCellValue(
                        row.getCell(2)).trim();

                String group = FORMATTER.formatCellValue(
                        row.getCell(3)).trim();

                String unit = FORMATTER.formatCellValue(
                        row.getCell(4)).trim();

                String description = FORMATTER.formatCellValue(
                        row.getCell(5)).trim();

                String minQuantity = FORMATTER.formatCellValue(
                        row.getCell(6)).trim();

                String maxRequest = FORMATTER.formatCellValue(
                        row.getCell(7)).trim();

                String purchaseQuantity = FORMATTER.formatCellValue(
                        row.getCell(8)).trim();

                String gtin = FORMATTER.formatCellValue(
                        row.getCell(9)).trim();

                String hsn = FORMATTER.formatCellValue(
                        row.getCell(10)).trim();

                if (name.isEmpty()) {
                    continue;
                }

                items.add(new String[]{
                        name,
                        itemCode,
                        foreignName,
                        group,
                        unit,
                        description,
                        minQuantity,
                        maxRequest,
                        purchaseQuantity,
                        gtin,
                        hsn
                });
            }

        } catch (IOException e) {

            LogsManager.error(
                    "Error reading Excel file: ",
                    filePath.toAbsolutePath().toString(),
                    e.getMessage()
            );

            throw new RuntimeException(
                    "Failed to read Excel file: " +
                            filePath.toAbsolutePath(),
                    e
            );
        }

        return items;
    }
    @Step("Get semi finished items from excel file")
    public static List<String[]> getSemiFinished(String excelFileName, String sheetName) {
        List<String[]> semiFinishedItems = new ArrayList<>();
        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException("Excel file not found: " + filePath.toAbsolutePath());
        }

        try (XSSFWorkbook workbook = new XSSFWorkbook(Files.newInputStream(filePath))) {
            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet not found: " + sheetName);
            }

            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) continue;

                String name = FORMATTER.formatCellValue(row.getCell(0)).trim();
                if (name.isEmpty()) continue;

                String itemCode = FORMATTER.formatCellValue(row.getCell(1)).trim();
                String foreignName = FORMATTER.formatCellValue(row.getCell(2)).trim();
                String group = FORMATTER.formatCellValue(row.getCell(3)).trim();
                String unit = FORMATTER.formatCellValue(row.getCell(4)).trim();
                String description = FORMATTER.formatCellValue(row.getCell(5)).trim();
                String minQuantity = FORMATTER.formatCellValue(row.getCell(6)).trim();
                String maxRequest = FORMATTER.formatCellValue(row.getCell(7)).trim();
                String purchaseQuantity = FORMATTER.formatCellValue(row.getCell(8)).trim();
                String gtin = FORMATTER.formatCellValue(row.getCell(9)).trim();
                String hsn = FORMATTER.formatCellValue(row.getCell(10)).trim();

                String secondUnit = row.getCell(11) != null ? FORMATTER.formatCellValue(row.getCell(11)).trim() : "";
                String equalizer = row.getCell(12) != null ? FORMATTER.formatCellValue(row.getCell(12)).trim() : "";

                // قراءة الـ Flags (مثل "1,1" أو "1 0")
                String[] pArr = parseFlags(row.getCell(13));
                String[] tArr = parseFlags(row.getCell(14));
                String[] rArr = parseFlags(row.getCell(15));
                String[] mArr = parseFlags(row.getCell(16));
                String[] iArr = parseFlags(row.getCell(17));

                // تجهيز القيم للوحدة الأولى [0] والوحدة الثانية [1]
                String mP = String.valueOf(pArr.length > 0 && pArr[0].equals("1"));
                String mT = String.valueOf(tArr.length > 0 && tArr[0].equals("1"));
                String mR = String.valueOf(rArr.length > 0 && rArr[0].equals("1"));
                String mM = String.valueOf(mArr.length > 0 && mArr[0].equals("1"));
                String mI = String.valueOf(iArr.length > 0 && iArr[0].equals("1"));

                String sP = String.valueOf(pArr.length > 1 && pArr[1].equals("1"));
                String sT = String.valueOf(tArr.length > 1 && tArr[1].equals("1"));
                String sR = String.valueOf(rArr.length > 1 && rArr[1].equals("1"));
                String sM = String.valueOf(mArr.length > 1 && mArr[1].equals("1"));
                String sI = String.valueOf(iArr.length > 1 && iArr[1].equals("1"));

                semiFinishedItems.add(new String[]{
                        name, itemCode, foreignName, group, unit, description,
                        minQuantity, maxRequest, purchaseQuantity, gtin, hsn,
                        secondUnit, equalizer,
                        mP, mT, mR, mM, mI, // 13 إلى 17 (الوحدة الأولى)
                        sP, sT, sR, sM, sI  // 18 إلى 22 (الوحدة الثانية)
                });
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file", e);
        }
        return semiFinishedItems;
    }

    // دالة مساعدة لتنظيف وفصل الـ Flags
    private static String[] parseFlags(org.apache.poi.ss.usermodel.Cell cell) {
        if (cell == null) return new String[]{"0", "0"};
        String val = FORMATTER.formatCellValue(cell).trim();
        String[] parts = val.split("[,\\s\"]+");
        return java.util.Arrays.stream(parts).filter(s -> !s.isEmpty()).toArray(String[]::new);
    }


    @Step("Get Components from Excel")
    public static List<ComponentData> getComponents(
            String excelFileName,
            String sheetName,
            String semiFinishedName) {

        List<ComponentData> components = new ArrayList<>();

        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException(
                    "Excel file not found: " +
                            filePath.toAbsolutePath()
            );
        }

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook(
                             Files.newInputStream(filePath))) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Row 0 = Headers
            // Column 0 = SemiFinishedName
            // Column 1 = ComponentItem
            // Column 2 = Unit
            // Column 3 = Quantity

            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String excelSemiFinishedName =
                        FORMATTER.formatCellValue(
                                row.getCell(0)
                        ).trim();

                String componentItem =
                        FORMATTER.formatCellValue(
                                row.getCell(1)
                        ).trim();

                String unit =
                        FORMATTER.formatCellValue(
                                row.getCell(2)
                        ).trim();

                String quantity =
                        FORMATTER.formatCellValue(
                                row.getCell(3)
                        ).trim();

                if (!excelSemiFinishedName.equals(semiFinishedName)) {
                    continue;
                }

                if (componentItem.isEmpty()) {
                    continue;
                }

                double quantityValue = quantity.isEmpty()
                        ? 0.0
                        : Double.parseDouble(quantity);

//                components.add(
//                        new ComponentData(
//                                componentItem,
//                                unit,
//                                quantityValue
//                        )
//                );
            }

        } catch (IOException e) {

            LogsManager.error(
                    "Error reading Components Excel: ",
                    filePath.toAbsolutePath().toString(),
                    e.getMessage()
            );

            throw new RuntimeException(
                    "Failed to read Components Excel: " +
                            filePath.toAbsolutePath(),
                    e
            );
        }

        LogsManager.info(
                "Components found for [" +
                        semiFinishedName +
                        "]: " +
                        components.size()
        );

        return components;
    }
    @Step("Get Manufacturing Components from Excel")
    public static List<ManufacturingComponentData> getManufacturingComponents(
            String excelFileName,
            String sheetName,
            String manufacturingName) {

        List<ManufacturingComponentData> components = new ArrayList<>();
        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException("Excel file not found: " + filePath.toAbsolutePath());
        }

        try (XSSFWorkbook workbook = new XSSFWorkbook(Files.newInputStream(filePath))) {
            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException("Sheet not found: " + sheetName);
            }

            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) {
                    continue;
                }

                // مطابقة الأعمدة تماماً مع شيت ManufacturingSemiFinished الجديد:
                String excelManufacturingName = FORMATTER.formatCellValue(row.getCell(0)).trim(); // العمود A: ManufacturingName
                String componentItem = FORMATTER.formatCellValue(row.getCell(1)).trim();         // العمود B: Semi-Finished (اسم النصف مصنع)
                String unit = FORMATTER.formatCellValue(row.getCell(2)).trim();                    // العمود C: Unit
                String quantity = FORMATTER.formatCellValue(row.getCell(3)).trim();                // العمود D: Quantity
                String costPercentage = FORMATTER.formatCellValue(row.getCell(4)).trim();          // العمود E: CostPercentage

                if (!excelManufacturingName.equals(manufacturingName) || componentItem.isEmpty()) {
                    continue;
                }

                double quantityValue = 0.0;
                double costPercentageValue = 0.0;

                try {
                    if (!quantity.isEmpty()) {
                        quantityValue = Double.parseDouble(quantity);
                    }
                    if (!costPercentage.isEmpty()) {
                        costPercentageValue = Double.parseDouble(costPercentage);
                    }
                } catch (NumberFormatException ex) {
                    LogsManager.info("⚠️ تخطي صف بسبب بيانات غير رقمية في الكمية: " + quantity);
                    continue;
                }

                components.add(new ManufacturingComponentData(
                        componentItem,
                        unit,
                        quantityValue,
                        costPercentageValue
                ));
            }

        } catch (IOException e) {
            LogsManager.error("Error reading Manufacturing Components Excel: ", filePath.toAbsolutePath().toString(), e.getMessage());
            throw new RuntimeException("Failed to read Manufacturing Components Excel: " + filePath.toAbsolutePath(), e);
        }

        LogsManager.info("Manufacturing Components found for [" + manufacturingName + "]: " + components.size());
        return components;
    }


    @Step("Get Warehouse Types from Excel")
    public static List<String[]> getWarehouseTypes(String excelFileName, String sheetName) {
        List<String[]> warehouseTypes = new ArrayList<>();

        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException(
                    "Excel file not found: " +
                            filePath.toAbsolutePath()
            );
        }

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook(
                             Files.newInputStream(filePath))) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Row 0 = headers
            // Start from Row 1 = first data row
            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String name = FORMATTER.formatCellValue(
                        row.getCell(0)
                ).trim();

                String foreignName = FORMATTER.formatCellValue(
                        row.getCell(1)
                ).trim();

                String code = FORMATTER.formatCellValue(
                        row.getCell(2)
                ).trim();

                // Ignore completely empty rows
                if (name.isEmpty()
                        && foreignName.isEmpty()
                        && code.isEmpty()) {
                    continue;
                }

                warehouseTypes.add(new String[]{
                        name,
                        foreignName,
                        code
                });
            }

        } catch (IOException e) {
            LogsManager.error(
                    "Error reading Excel file: ",
                    filePath.toAbsolutePath().toString(),
                    e.getMessage()
            );

            throw new RuntimeException(
                    "Failed to read Excel file: " +
                            filePath.toAbsolutePath(),
                    e
            );
        }

        return warehouseTypes;
    }

    @Step("Get Employee Groups from Excel")
    public static List<String[]> getEmpGroups(String excelFileName, String sheetName) {

        List<String[]> empGroups = new ArrayList<>();

        Path filePath = TEST_DATA_PATH.resolve(excelFileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException(
                    "Excel file not found: " +
                            filePath.toAbsolutePath()
            );
        }

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook(
                             Files.newInputStream(filePath))) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            // Row 0 = headers
            // Start from Row 1 = first data row
            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String name = FORMATTER.formatCellValue(
                        row.getCell(0)
                ).trim();

                String foreignName = FORMATTER.formatCellValue(
                        row.getCell(1)
                ).trim();

                // Ignore completely empty rows
                if (name.isEmpty()
                        && foreignName.isEmpty()) {
                    continue;
                }

                empGroups.add(new String[]{
                        name,
                        foreignName
                });
            }

        } catch (IOException e) {

            LogsManager.error(
                    "Error reading Excel file: ",
                    filePath.toAbsolutePath().toString(),
                    e.getMessage()
            );

            throw new RuntimeException(
                    "Failed to read Excel file: " +
                            filePath.toAbsolutePath(),
                    e
            );
        }

        return empGroups;
    }
}
