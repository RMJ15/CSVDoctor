package csvdoctor.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CsvExtensionCheckerTest {

    @Test
    public void isCsvFile() {
        CsvExtensionChecker extensionChecker = new CsvExtensionChecker();
        boolean result = extensionChecker.isCsvFile("src/test/resources/sample-simple.csv");
        assertEquals(true, result);
    }

    @Test
    public void isNotCsvFile() {
        CsvExtensionChecker extensionChecker = new CsvExtensionChecker();
        boolean result = extensionChecker.isCsvFile("src/test/resources/file.CSV");
        assertEquals(false, result);
    }

    @Test
    public void isTxtFile() {
        CsvExtensionChecker extensionChecker = new CsvExtensionChecker();
        boolean result = extensionChecker.isCsvFile("src/test/resources/file.txt");
        assertEquals(false, result);
    }


}