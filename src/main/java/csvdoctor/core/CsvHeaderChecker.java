package csvdoctor.core;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CsvHeaderChecker {
    public String checkHeader(String fileName) {
        String result = "";
        try (BufferedReader buffer = new BufferedReader(new FileReader(fileName))) {
            String line = buffer.readLine();
            result = (line != null && !line.equals("")) ? line : "Нет заголовка файла или файл пуст";

            System.out.println(result);

        } catch (FileNotFoundException e) {
            System.out.println("Нет такого файла или каталога");

        } catch (IOException e) {
            result = String.valueOf(new RuntimeException(e));

        }

        return result;
    }
}
