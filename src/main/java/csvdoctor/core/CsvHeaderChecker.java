package csvdoctor.core;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CsvHeaderChecker {
    public void checkHeader(String fileName) {
        try (BufferedReader buffer = new BufferedReader(new FileReader(fileName))) {
            String line = buffer.readLine();
            String result = (line != null && !line.equals("")) ? line : "Нет заголовка файла или файл пуст";

            System.out.println(result);

        } catch (FileNotFoundException e) {
            System.out.println("Нет такого файла или каталога");

        } catch (IOException e) {
            throw new RuntimeException(e);

        }
    }
}
