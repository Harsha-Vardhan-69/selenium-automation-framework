package com.framework.data;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;

public class CsvDataReaderTest {
    private static final List<Map<String, String>> SAMPLE_ROWS = List.of(
            Map.of("TestCase", "TCCSV01", "Value", "alpha"),
            Map.of("TestCase", "TCCSV02", "Value", "beta"));

    @Test
    public void readsRowsByHeader() throws Exception {
        assertEquals(CsvDataReader.read("testdata/classpath-sample.csv"), SAMPLE_ROWS);
    }

    @Test
    public void acceptsProjectPath() throws Exception {
        assertEquals(CsvDataReader.read("src/test/resources/testdata/classpath-sample.csv"), SAMPLE_ROWS);
    }

    @Test
    public void keepsQuotedCommasAndBlankValues() throws Exception {
        List<Map<String, String>> rows = CsvDataReader.read("testdata/loginShowsError.csv");

        assertEquals(rows.get(1).get("expectedError"), "Epic sadface: Sorry, this user has been locked out.");
        assertEquals(rows.get(2).get("username"), "");
    }

    @Test
    public void failsForMissingFile() {
        assertThrows(IOException.class, () -> CsvDataReader.read("testdata/missing.csv"));
    }
}
