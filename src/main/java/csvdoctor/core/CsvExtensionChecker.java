package csvdoctor.core;

import java.io.File;

public class CsvExtensionChecker {
    File file = null;

    public boolean isCsvFile(String fileName) {
        file = new File(fileName);
        String extensionFile = file.getName();

        return extensionFile.endsWith(".csv");

    }
}
