
package com.apitesting.testdata;

import org.apache.poi.ss.usermodel.*;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    public static Object[][] getUserTestData() {

        List<Object[]> testData = new ArrayList<>();

        try (InputStream input = ExcelUtils.class
                .getClassLoader()
                .getResourceAsStream("testdata/UserTestData.xlsx")) {

            if (input == null) {
                throw new RuntimeException(
                        "UserTestData.xlsx file not found!"
                );
            }

            Workbook workbook = WorkbookFactory.create(input);

            Sheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            // Start from row 1 because row 0 contains headings
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String userIdValue = formatter.formatCellValue(
                        row.getCell(0)
                ).trim();

                String expectedName = formatter.formatCellValue(
                        row.getCell(1)
                ).trim();

                // Skip empty rows
                if (userIdValue.isEmpty() || expectedName.isEmpty()) {
                    continue;
                }

                int userId = Integer.parseInt(userIdValue);

                testData.add(new Object[]{
                        userId,
                        expectedName
                });
            }

            workbook.close();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error reading Excel test data", e
            );
        }

        return testData.toArray(new Object[0][]);
    }
}
