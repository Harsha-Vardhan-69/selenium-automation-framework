package com.framework.data;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;

public class TestDataProvidersTest {
    private static final String[] SHEETS = { "Login", "Products" };

    @Test
    public void joinsSheetsByDataSet() {
        Map<String, String> loginA = Map.of("DataSet", "A", "user", "first");
        Map<String, String> loginB = Map.of("DataSet", "B", "user", "second");
        Map<String, String> productA = Map.of("DataSet", "A", "product", "backpack");
        Map<String, String> productB = Map.of("DataSet", "B", "product", "light");

        Object[][] rows = build(List.of(loginA, loginB), List.of(productB, productA));

        assertEquals(rows, new Object[][] { { loginA, productA }, { loginB, productB } });
    }

    @Test
    public void joinsSheetsByRowOrderWithoutDataSet() {
        Map<String, String> login = Map.of("user", "first");
        Map<String, String> product = Map.of("product", "backpack");

        assertEquals(build(List.of(login), List.of(product)), new Object[][] { { login, product } });
    }

    @Test
    public void rejectsDifferentDataSets() {
        assertThrows(IllegalStateException.class,
                () -> build(List.of(Map.of("DataSet", "A")), List.of(Map.of("DataSet", "B"))));
    }

    @Test
    public void rejectsDuplicateDataSets() {
        assertThrows(IllegalStateException.class,
                () -> build(List.of(Map.of("DataSet", "A"), Map.of("DataSet", "A")), List.of(Map.of("DataSet", "A"))));
    }

    @Test
    public void rejectsDifferentRowCounts() {
        assertThrows(IllegalStateException.class,
                () -> build(List.of(Map.of("user", "first")), List.of()));
    }

    private static Object[][] build(List<Map<String, String>> logins, List<Map<String, String>> products) {
        return TestDataProviders.buildMultiSheetData(SHEETS, List.of(logins, products), "TC00", "test");
    }
}
