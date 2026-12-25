package csvdoctor.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CsvHeaderCheckerTest {

    CsvHeaderChecker headerChecker = new CsvHeaderChecker();

    @Test
    void checkHeader() {
        String result = headerChecker.checkHeader("src/test/resources/sample-simple.csv");
        String expected = "id,first_name,last_name,email,age,city,salary,joined";
        assertEquals(expected, result);
    }

    @Test
    void checkHeaderEmptyFile() {
        String result = headerChecker.checkHeader("src/test/resources/empty.csv");
        String expected = "Нет заголовка файла или файл пуст";
        assertEquals(expected, result);

    }

}