package com.framework.data;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

import java.util.Map;
import org.testng.annotations.Test;

public class ExcelDataReaderTest {
    private static final String WORKBOOK = "testdata/testdata.xlsx";

    @Test
    public void readsRowsByHeader() throws Exception {
        Map<String, String> checkout = ExcelDataReader.read(WORKBOOK, "Checkout").get(0);

        assertEquals(checkout, Map.of("TestCase", "TC03", "DataSet", "standard", "FirstName", "Test",
                "LastName", "User", "PostalCode", "12345", "ExpectedTotal", "$32.39"));
    }

    @Test
    public void changingRowsDoesNotAffectLaterReads() throws Exception {
        ExcelDataReader.read(WORKBOOK, "Checkout").get(0).put("FirstName", "Changed");

        assertEquals(ExcelDataReader.read(WORKBOOK, "Checkout").get(0).get("FirstName"), "Test");
    }

    @Test
    public void failsForMissingSheet() {
        assertThrows(IllegalArgumentException.class, () -> ExcelDataReader.read(WORKBOOK, "Missing"));
    }
}
